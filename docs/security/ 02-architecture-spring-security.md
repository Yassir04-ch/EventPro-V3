1. Architecture des filtres
    * DelegatingFilterProxy : DelegatingFilterProxy est un filtre Servlet qui fait le lien entre le conteneur Servlet (Tomcat) et les composants Spring Security.
    * FilterChainProxy : FilterChainProxy est le filtre principal de Spring Security. Il sélectionne et exécute la SecurityFilterChain adaptée à chaque requête HTTP.
    * SecurityFilterChain : SecurityFilterChain est une chaîne qui regroupe plusieurs filtres responsables de la sécurité des requêtes HTTP.
    * BasicAuthenticationFilter : BasicAuthenticationFilter est un filtre qui traite les identifiants envoyés dans l'en-tête HTTP Authorization avec le mécanisme HTTP Basic Authentication.
    * UsernamePasswordAuthenticationFilter : UsernamePasswordAuthenticationFilter est un filtre qui récupère le nom d'utilisateur et le mot de passe envoyés depuis un formulaire de connexion (Form Login).
    * ExceptionTranslationFilter : ExceptionTranslationFilter est un filtre qui gère les exceptions liées à la sécurité et les transforme en réponses HTTP adaptées, comme 401 et 403.
    * AuthorizationFilter : AuthorizationFilter est un filtre qui vérifie si l'utilisateur possède les autorisations nécessaires pour accéder à une ressource ou effectuer une action.