# TP Flutter : guide

## Lancer le projet
Ce ZIP contient le code. Les dossiers de plateforme (android, windows, web) sont à générer chez vous.

1. Décompresser le ZIP et ouvrir le dossier `tp_flutter` dans VS Code ou Android Studio.
2. Dans le terminal, à l'intérieur de ce dossier :

       flutter create .
       flutter pub get
       flutter run

`flutter create .` (avec le point) ajoute les dossiers manquants et conserve les fichiers de `lib/`.

## Organisation
    lib/
      main.dart            point d'entrée et état de connexion
      models/              user.dart, movie.dart, task.dart
      core/                constants.dart (clé API TMDB, URLs)
      services/            api_service.dart (appel à l'API, page par page)
      views/
        login_page.dart    authentification
        home_page.dart     AppBar + Drawer + page choisie
        app_drawer.dart    menu latéral
        movies_page.dart   grille de films avec scroll infini
        movie_card.dart    carte d'un film (affiche + titre)
        todo_page.dart     to do list
    assets/images/         affiches

## Fonctionnement
- `main.dart` garde `_isAuthenticated` et `_currentUser`. Non connecté : `LoginPage`. Connecté : `HomePage`.
- `LoginPage` envoie l'utilisateur à `main.dart` avec le callback `onLogin`.
- `setState()` redessine l'écran après un changement.
- Films : `ApiService.getPopularMovies(page:)` appelle TMDB. `MoviesPage` charge la page 1 au démarrage,
  puis la page suivante quand on arrive près du bas de la grille (`ScrollController`). Les nouveaux films
  sont ajoutés à la liste (`addAll`). Toucher une carte affiche le résumé.
- `IndexedStack` affiche Films ou To Do List sans perdre leur contenu.
- Logout appelle `onLogout`, et la page de connexion revient.

## API TMDB
Les affiches viennent maintenant de internet (TMDB). La clé est dans `lib/core/constants.dart` : remplacez-la
par la vôtre (themoviedb.org > Settings > API) et ne la publiez pas sur GitHub.
Android : vérifiez que `android/app/src/main/AndroidManifest.xml` contient
`<uses-permission android:name="android.permission.INTERNET"/>` (avant `<application>`).
Le dossier `assets/images/` n'est plus utilisé pour les films.

## Tests à faire
| Action | Résultat attendu |
|---|---|
| Se connecter avec les champs vides | 3 messages d'erreur |
| Nom `Y`, email `abc`, mot de passe `123` | 3 messages d'erreur |
| Cliquer sur l'icône œil | mot de passe visible, puis caché |
| `Youness Khamlichi`, email valide, `123456` | page Films |
| Ouvrir le menu | initiales YK, nom, email, 3 éléments |
| Faire défiler la grille vers le bas | de nouveaux films se chargent (cercle en bas) |
| Toucher une carte | le résumé du film s'affiche |
| Ajouter, cocher, supprimer une tâche | la liste se met à jour |
| Changer de page puis revenir | les tâches sont toujours là |
| Logout | retour à la page de connexion, champs vides |

## Différences avec les PDF (à connaître)
- TP1 : le Login s'ouvrait depuis le Drawer. Ici la connexion est la première page, selon votre consigne.
  L'en-tête « Menu » et l'option « Login » d'avant connexion n'existent donc pas.
- TP1 : le texte demande un dossier `views` et la capture montre `screens`. Le projet suit le texte.
- Films : remplacés par une grille alimentée par l'API TMDB avec scroll infini (comme le prof).
- La connexion est simulée : tout formulaire valide est accepté. Les bonus ne sont pas faits.
- Les tâches ne sont pas enregistrées : elles disparaissent après Logout ou fermeture.
