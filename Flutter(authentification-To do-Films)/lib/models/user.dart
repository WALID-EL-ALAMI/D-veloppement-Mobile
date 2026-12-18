class User {
  final String id;
  final String name;
  final String email;
  final String password;
  final DateTime createdAt;

  User({
    required this.id,
    required this.name,
    required this.email,
    required this.password,
    required this.createdAt,
  });

  String getInitials() {
    final words = name.trim().split(RegExp(r'\s+'));

    if (words.first.isEmpty) return '';

    String initials = words.first[0];
    if (words.length > 1) {
      initials += words.last[0];
    }
    return initials.toUpperCase();
  }
}
