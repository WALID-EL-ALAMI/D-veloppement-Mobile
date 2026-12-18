import 'package:flutter/material.dart';

import '../models/movie.dart';
import '../services/api_service.dart';
import 'movie_card.dart';

class MoviesPage extends StatefulWidget {
  const MoviesPage({super.key});

  @override
  State<MoviesPage> createState() => _MoviesPageState();
}

class _MoviesPageState extends State<MoviesPage> {
  final ApiService _apiService = ApiService();
  final ScrollController _scrollController = ScrollController();

  final List<Movie> _movies = [];
  int _currentPage = 1;
  bool _isLoading = false;
  bool _hasMore = true;
  String? _error;

  static const int _maxPage = 500;

  @override
  void initState() {
    super.initState();
    _scrollController.addListener(_onScroll);
    _fetchMovies();
  }

  @override
  void dispose() {
    _scrollController.dispose();
    super.dispose();
  }

  void _onScroll() {
    final position = _scrollController.position;
    if (position.pixels >= position.maxScrollExtent - 300) {
      _fetchMovies();
    }
  }

  Future<void> _fetchMovies() async {
    if (_isLoading || !_hasMore) return;

    setState(() {
      _isLoading = true;
      _error = null;
    });

    try {
      final newMovies = await _apiService.getPopularMovies(page: _currentPage);
      if (!mounted) return;
      setState(() {
        final ids = _movies.map((m) => m.id).toSet();
        _movies.addAll(newMovies.where((m) => !ids.contains(m.id)));
        _currentPage++;
        _hasMore = newMovies.isNotEmpty && _currentPage <= _maxPage;
        _isLoading = false;
      });
    } catch (e) {
      debugPrint("Erreur : $e");
      if (!mounted) return;
      setState(() {
        _error = "Impossible de charger les films. Vérifiez la connexion.";
        _isLoading = false;
      });
    }
  }

  void _showDetails(Movie movie) {
    showModalBottomSheet(
      context: context,
      builder: (context) => Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          mainAxisSize: MainAxisSize.min,
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(
              movie.title,
              style: const TextStyle(fontSize: 20, fontWeight: FontWeight.bold),
            ),
            const SizedBox(height: 8),
            Text(movie.overview.isEmpty
                ? "Pas de résumé disponible."
                : movie.overview),
          ],
        ),
      ),
    );
  }

  Widget _buildBody() {
    if (_movies.isEmpty && _isLoading) {
      return const Center(child: CircularProgressIndicator());
    }

    if (_movies.isEmpty && _error != null) {
      return Center(
        child: Column(
          mainAxisSize: MainAxisSize.min,
          children: [
            Text(_error!),
            const SizedBox(height: 12),
            ElevatedButton(
              onPressed: _fetchMovies,
              child: const Text("Réessayer"),
            ),
          ],
        ),
      );
    }

    return Column(
      children: [
        Expanded(
          child: GridView.builder(
            controller: _scrollController,
            padding: const EdgeInsets.all(10),
            gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
              crossAxisCount: 2,
              crossAxisSpacing: 10,
              mainAxisSpacing: 10,
              childAspectRatio: 0.7,
            ),
            itemCount: _movies.length,
            itemBuilder: (context, index) {
              final movie = _movies[index];
              return MovieCard(movie: movie, onTap: () => _showDetails(movie));
            },
          ),
        ),

        if (_isLoading)
          const Padding(
            padding: EdgeInsets.all(12),
            child: CircularProgressIndicator(),
          ),

        if (_error != null && _movies.isNotEmpty)
          Padding(
            padding: const EdgeInsets.all(8),
            child: TextButton(
              onPressed: _fetchMovies,
              child: Text("$_error Toucher pour réessayer."),
            ),
          ),
      ],
    );
  }

  @override
  Widget build(BuildContext context) {
    return Theme(
      data: ThemeData.dark(useMaterial3: true),
      child: Material(
        color: const Color(0xFF151515),
        child: _buildBody(),
      ),
    );
  }
}
