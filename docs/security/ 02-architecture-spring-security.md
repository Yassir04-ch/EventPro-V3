1. Architecture des filtres
    * DelegatingFilterProxy : DelegatingFilterProxy est un filtre Servlet qui fait le lien entre le conteneur Servlet (Tomcat) et les composants Spring Security.
    * FilterChainProxy : FilterChainProxy est le filtre principal de Spring Security. Il sélectionne et exécute la SecurityFilterChain adaptée à chaque requête HTTP.
    * SecurityFilterChain : SecurityFilterChain est une chaîne qui regroupe plusieurs filtres responsables de la sécurité des requêtes HTTP.
    * BasicAuthenticationFilter : BasicAuthenticationFilter est un filtre qui traite les identifiants envoyés dans l'en-tête HTTP Authorization avec le mécanisme HTTP Basic Authentication.
    * UsernamePasswordAuthenticationFilter : UsernamePasswordAuthenticationFilter est un filtre qui récupère le nom d'utilisateur et le mot de passe envoyés depuis un formulaire de connexion (Form Login).
    * ExceptionTranslationFilter : ExceptionTranslationFilter est un filtre qui gère les exceptions liées à la sécurité et les transforme en réponses HTTP adaptées, comme 401 et 403.
    * AuthorizationFilter : AuthorizationFilter est un filtre qui vérifie si l'utilisateur possède les autorisations nécessaires pour accéder à une ressource ou effectuer une action.
2. Architecture de l'authentification

   * Authentication : est une interface qui représente l'identité d'un utilisateur et son état d'authentification. Elle contient notamment son principal, ses credentials et ses authorities.

   * AuthenticationManager : est une interface responsable de la coordination du processus d'authentification.
   
   * ProviderManager : est l'implémentation principale de AuthenticationManager. Il gère plusieurs AuthenticationProvider et leur délègue les demandes d'authentification.

   * AuthenticationProvider : est une interface qui définit le mécanisme de traitement et de vérification des informations d'authentification.
   
   * DaoAuthenticationProvider : est une implémentation de AuthenticationProvider qui authentifie les utilisateurs à partir des informations récupérées par UserDetailsService et vérifie leurs mots de passe avec PasswordEncoder.
   
   * UserDetailsService : est une interface qui permet de récupérer les informations d'un utilisateur à partir de son nom d'utilisateur (username).

   * UserDetails : est une interface qui représente les informations d'un utilisateur nécessaires à son authentification et à son autorisation, notamment son username, son password et ses authorities.

   * PasswordEncoder : est une interface qui permet de hacher les mots de passe et de vérifier leur correspondance lors de l'authentification.

   * SecurityContextHolder : est une classe qui permet d'accéder au SecurityContext contenant les informations de l'utilisateur actuellement authentifié, notamment son objet Authentication et ses authorities.

3. Gestion des rôles et authorities

   * Role : Un role représente une catégorie d'utilisateur qui définit ses responsabilités générales et les accès autorisés dans l'application.

   * GrantedAuthority : est une interface de Spring Security qui représente une autorité ou une permission accordée à un utilisateur.

   * Le préfixe ROLE_ : Dans Spring Security, le préfixe ROLE_ est utilisé pour identifier les rôles et les distinguer des autres authorities.

   * Différence entre hasRole() et hasAuthority()
       - hasRole() : vérifie un role en ajoutant automatiquement le préfixe ROLE_.
       - hasAuthority() : vérifie une autorité exacte, sans ajouter automatiquement de préfixe.