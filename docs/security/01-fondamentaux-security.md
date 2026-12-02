2. Authentication et Authorization
Authentication
    L'authentification permet de vérifier l'identité d'un utilisateur à partir de ses identifiants.

Authorization
    L'autorisation permet de vérifier si un utilisateur possède les droits nécessaires pour effectuer une action.

Différence entre 401 et 403
    401 : Authentification absente ou invalide, exemple : mot de passe incorrect
    403 : Accès interdit, exemple : client qui tente d'accéder à une ressource réservée à admin

2. Roles, Permissions et Authorities
    Role : représente le type d'utilisateur.
    Permission : représente une action autorisée.
    GrantedAuthority : représente une autorité reconnue par Spring Security

3. Principle of Least Privilege
   Le principe du moindre privilège consiste à attribuer à chaque utilisateur uniquement les droits nécessaires à ses responsabilités.

4. Principales attaques de sécurité
   Brute Force : Tentatives répétées de mots de passe pour accéder à un compte.
         Protection : validation et encodage des données, CSP et utilisation sécurisée du HTML.

   Cross-Site Scripting (XSS) : Injection de code JavaScript malveillant dans une application Web.
         Protection : validation et encodage des données, CSP et utilisation sécurisée du HTML.

   Cross-Site Request Forgery (CSRF) : Une attaque qui pousse un utilisateur authentifié à effectuer une action non souhaitée.
         Protection : tokens CSRF, configuration des cookies et vérification de l'origine.

   Session Fixation : L'attaquant tente d'imposer un identifiant de session connu à la victime.
         Protection : régénération de l'identifiant de session après authentification.

   Session Hijacking : Vol d'un identifiant de session pour prendre le contrôle d'une session utilisateur.
         Protection : HTTPS, cookies sécurisés, expiration des sessions et déconnexion.

   Broken Object Level Authorization (BOLA) : Accès non autorisé à une ressource appartenant à un autre utilisateur en manipulant son identifiant.
        Exemple EventPro : un CLIENT modifie l'ID d'une réservation pour consulter celle d'un autre CLIENT.
        Protection : vérification de la propriété de la ressource côté backend, notamment dans la couche Service.

6. HTTPS et TLS

    HTTPS sécurise les communications entre le client et le serveur grâce au protocole TLS.
    
    Les trois propriétés principales :
      Confidentialité : protection des données échangées.
      Intégrité : détection des modifications des données.
      Authenticité : vérification de l'identité du serveur.
    
    Base64 et chiffrement
       HTTP Basic Authentication utilise Base64 pour encoder les identifiants.
       Base64 n'est pas un mécanisme de chiffrement. HTTPS est donc indispensable pour protéger les identifiants pendant leur transmission.
    
    HSTS
       HTTP Strict Transport Security (HSTS) permet d'indiquer au navigateur qu'il doit utiliser HTTPS pour communiquer avec le serveur.

    