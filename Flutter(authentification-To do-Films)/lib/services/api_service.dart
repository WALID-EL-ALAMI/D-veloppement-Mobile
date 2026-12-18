import 'dart:convert';

import 'package:http/http.dart' as http;

import '../core/constants.dart';
import '../models/movie.dart';

class ApiService {
  Future<List<Movie>> getPopularMovies({int page = 1}) async {
    final response = await http.get(
      Uri.parse(
        "${Constants.baseUrl}/movie/popular"
        "?api_key=${Constants.apiKey}&language=fr-FR&page=$page",
      ),
    );

    if (response.statusCode == 200) {
      final List data = json.decode(response.body)['results'];
      return data.map((json) => Movie.fromJson(json)).toList();
    } else {
      throw Exception("Erreur de chargement des films");
    }
  }
}
