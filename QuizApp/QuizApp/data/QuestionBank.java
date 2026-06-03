package com.example.myapplication.data;

import java.util.Arrays;
import java.util.List;

public class QuestionBank {

    // ==================== SPORT ====================

    public List<Question> getSportEasy() {
        return Arrays.asList(
            new Question("Dans quel sport utilise-t-on un ballon rond ?",
                Arrays.asList("Rugby", "Football", "Basketball", "Tennis"), 1),
            new Question("Combien de joueurs y a-t-il dans une équipe de football ?",
                Arrays.asList("9", "10", "11", "12"), 2),
            new Question("Quel pays a remporté la Coupe du Monde 2018 ?",
                Arrays.asList("Brésil", "Allemagne", "France", "Argentine"), 2),
            new Question("Dans quel sport marque-t-on des 'essais' ?",
                Arrays.asList("Football", "Rugby", "Basketball", "Hockey"), 1),
            new Question("Combien de sets faut-il gagner pour remporter un match de tennis en Grand Chelem (hommes) ?",
                Arrays.asList("2", "3", "4", "5"), 1),
            new Question("Quel sport se joue avec une raquette et un volant ?",
                Arrays.asList("Tennis de table", "Squash", "Badminton", "Padel"), 2),
            new Question("Aux Jeux Olympiques, de quelle couleur est la médaille la plus prestigieuse ?",
                Arrays.asList("Argent", "Bronze", "Or", "Platine"), 2),
            new Question("Combien de joueurs composent une équipe de basketball ?",
                Arrays.asList("4", "5", "6", "7"), 1),
            new Question("Dans quel pays sont nés les Jeux Olympiques antiques ?",
                Arrays.asList("Rome", "Égypte", "Grèce", "Turquie"), 2),
            new Question("Quel sport pratique Rafael Nadal ?",
                Arrays.asList("Golf", "Tennis", "Natation", "Cyclisme"), 1)
        );
    }

    public List<Question> getSportMedium() {
        return Arrays.asList(
            new Question("Combien de points vaut un panier à 3 points au basketball ?",
                Arrays.asList("2", "3", "4", "5"), 1),
            new Question("Quel club a remporté le plus de Ligues des Champions ?",
                Arrays.asList("FC Barcelone", "Bayern Munich", "Real Madrid", "AC Milan"), 2),
            new Question("En quelle année la France a-t-elle remporté sa première Coupe du Monde ?",
                Arrays.asList("1994", "1998", "2002", "2006"), 1),
            new Question("Combien de km mesure un marathon ?",
                Arrays.asList("40 km", "41,195 km", "42,195 km", "45 km"), 2),
            new Question("Qui détient le record du monde du 100m masculin ?",
                Arrays.asList("Carl Lewis", "Tyson Gay", "Justin Gatlin", "Usain Bolt"), 3),
            new Question("Dans quel sport parle-t-on de 'smash' ?",
                Arrays.asList("Football", "Rugby", "Volleyball", "Hockey"), 2),
            new Question("Combien de Grand Chelems Rafael Nadal a-t-il remporté ?",
                Arrays.asList("14", "16", "20", "22"), 3),
            new Question("Quel pays a le plus de titres en Coupe du Monde de football ?",
                Arrays.asList("Argentine", "Allemagne", "Brésil", "France"), 2),
            new Question("En NBA, combien de temps dure chaque quart-temps ?",
                Arrays.asList("8 min", "10 min", "12 min", "15 min"), 2),
            new Question("Quel nageur a remporté le plus de médailles olympiques ?",
                Arrays.asList("Mark Spitz", "Ian Thorpe", "Michael Phelps", "Ryan Lochte"), 2)
        );
    }

    public List<Question> getSportHard() {
        return Arrays.asList(
            new Question("Quel est le record du monde du 100m masculin ?",
                Arrays.asList("9.56s", "9.58s", "9.63s", "9.69s"), 1),
            new Question("Combien de Tours de France Lance Armstrong a-t-il remportés avant d'être disqualifié ?",
                Arrays.asList("5", "6", "7", "8"), 2),
            new Question("En quelle année le FC Barcelone a-t-il réalisé son premier triplé Ligue/Coupe/Champions ?",
                Arrays.asList("1999", "2006", "2009", "2011"), 2),
            new Question("Quel joueur de NBA a marqué 100 points lors d'un seul match ?",
                Arrays.asList("Michael Jordan", "Wilt Chamberlain", "Kobe Bryant", "LeBron James"), 1),
            new Question("Dans quel pays se sont déroulés les JO d'été de 1968 ?",
                Arrays.asList("Japon", "États-Unis", "Mexique", "France"), 2),
            new Question("Quel est le surnom de la boxe en référence à Muhammad Ali ?",
                Arrays.asList("The King", "The Greatest", "The Champion", "The Legend"), 1),
            new Question("Combien de fois Ayrton Senna a-t-il été champion du monde de F1 ?",
                Arrays.asList("2", "3", "4", "5"), 1),
            new Question("Quel pays a organisé la Coupe du Monde 2002 ?",
                Arrays.asList("Japon seul", "Corée du Sud seule", "Japon et Corée du Sud", "Chine"), 2),
            new Question("Combien de slam dunks peut-on tenter au concours de dunk NBA ?",
                Arrays.asList("3", "4", "5", "6"), 2),
            new Question("En quelle année Pelé a-t-il remporté sa première Coupe du Monde ?",
                Arrays.asList("1954", "1958", "1962", "1966"), 1)
        );
    }

    // ==================== JEUX VIDÉO ====================

    public List<Question> getGamingEasy() {
        return Arrays.asList(
            new Question("Quel est le plombier le plus célèbre des jeux vidéo ?",
                Arrays.asList("Luigi", "Mario", "Wario", "Toad"), 1),
            new Question("Dans quel jeu incarne-t-on un détective privé qui cherche son fils ?",
                Arrays.asList("GTA V", "Red Dead Redemption", "Heavy Rain", "L.A. Noire"), 2),
            new Question("Quelle console portable est fabriquée par Nintendo ?",
                Arrays.asList("PlayStation Portable", "Game Boy", "Xbox Portable", "Atari Lynx"), 1),
            new Question("Quel est l'ennemi principal de Mario ?",
                Arrays.asList("Koopa", "Goomba", "Bowser", "Wario"), 2),
            new Question("Dans Pokémon, quel est le starter Feu de la première génération ?",
                Arrays.asList("Salamèche", "Carapuce", "Bulbizarre", "Pikachu"), 0),
            new Question("Quel jeu de combat met en scène Ryu et Ken ?",
                Arrays.asList("Mortal Kombat", "Tekken", "Street Fighter", "King of Fighters"), 2),
            new Question("Dans quel jeu construit-on des maisons en blocs ?",
                Arrays.asList("Roblox", "Fortnite", "Minecraft", "Terraria"), 2),
            new Question("Qui est la princesse à sauver dans The Legend of Zelda ?",
                Arrays.asList("Peach", "Zelda", "Daisy", "Rosalina"), 1),
            new Question("Quel est le nom du protagoniste de la saga Halo ?",
                Arrays.asList("Master Chief", "Doom Slayer", "Marcus Fenix", "Commander Shepard"), 0),
            new Question("Quelle société a créé la PlayStation ?",
                Arrays.asList("Microsoft", "Nintendo", "Sega", "Sony"), 3)
        );
    }

    public List<Question> getGamingMedium() {
        return Arrays.asList(
            new Question("Dans The Witcher 3, quel est le nom du sorcier principal ?",
                Arrays.asList("Geralt de Riv", "Ciri", "Yennefer", "Triss"), 0),
            new Question("Quelle année est sortie GTA V ?",
                Arrays.asList("2011", "2012", "2013", "2014"), 2),
            new Question("Dans Dark Souls, qui est le boss final du premier jeu ?",
                Arrays.asList("Ornstein", "Gwyn", "Seath", "Quatre Rois"), 1),
            new Question("Combien de personnages jouables y a-t-il dans Super Smash Bros. Ultimate ?",
                Arrays.asList("62", "74", "82", "89"), 2),
            new Question("Quel studio a développé Red Dead Redemption 2 ?",
                Arrays.asList("Ubisoft", "Naughty Dog", "Rockstar Games", "CD Projekt Red"), 2),
            new Question("Dans Fortnite, combien de joueurs partent en jeu classique Battle Royale ?",
                Arrays.asList("50", "75", "100", "150"), 2),
            new Question("Quel est le nom complet de Link dans The Legend of Zelda ?",
                Arrays.asList("Link est son vrai nom", "Link Hero of Time", "Link of Hyrule", "Link n'a pas de nom de famille"), 0),
            new Question("Dans quel jeu incarne-t-on Joel et Ellie ?",
                Arrays.asList("Uncharted", "The Last of Us", "Horizon Zero Dawn", "Ghost of Tsushima"), 1),
            new Question("Quelle est la devise de Nintendo ?",
                Arrays.asList("Play Beyond", "Jump In", "Do Not Disturb", "Play it your way"), 0),
            new Question("Quel FPS a lancé la popularité des battle royale ?",
                Arrays.asList("PUBG", "Fortnite", "H1Z1", "Arma 3"), 2)
        );
    }

    public List<Question> getGamingHard() {
        return Arrays.asList(
            new Question("En quelle année est sorti le premier jeu Doom ?",
                Arrays.asList("1991", "1992", "1993", "1994"), 2),
            new Question("Quel est le nom du cheval de Link dans Ocarina of Time ?",
                Arrays.asList("Épona", "Arion", "Pégase", "Foudre"), 0),
            new Question("Dans Final Fantasy VII, qui est le villain principal ?",
                Arrays.asList("Sephiroth", "Cloud", "Rufus", "Hojo"), 0),
            new Question("Quel studio japonais a créé la saga Metal Gear Solid ?",
                Arrays.asList("Square Enix", "Capcom", "Konami", "Bandai Namco"), 2),
            new Question("Combien de jeux principaux composent la saga Souls de FromSoftware ?",
                Arrays.asList("3", "4", "5", "6"), 2),
            new Question("Quel personnage de Mortal Kombat crie 'Flawless Victory' ?",
                Arrays.asList("Scorpion", "Sub-Zero", "Shang Tsung", "L'annonceur"), 3),
            new Question("Dans Hollow Knight, quel est le nom du royaume oublié ?",
                Arrays.asList("Silksong", "Hallownest", "Deepnest", "Forgotten Cross"), 1),
            new Question("Quelle est la vraie identité de Joker dans Persona 5 ?",
                Arrays.asList("Ryuji Sakamoto", "Yusuke Kitagawa", "Ren Amamiya", "Akira Kurusu"), 2),
            new Question("En quelle année est sorti le premier Pokémon en Europe ?",
                Arrays.asList("1996", "1998", "1999", "2000"), 2),
            new Question("Quel est le niveau maximum dans Diablo II ?",
                Arrays.asList("75", "90", "99", "100"), 2)
        );
    }

    // ==================== POP CULTURE ====================

    public List<Question> getPopCultureEasy() {
        return Arrays.asList(
            new Question("Quel est le prénom du héros de Naruto ?",
                Arrays.asList("Sasuke", "Naruto", "Sakura", "Kakashi"), 1),
            new Question("Dans One Piece, quel est le rêve de Monkey D. Luffy ?",
                Arrays.asList("Devenir le meilleur épéiste", "Trouver le One Piece", "Devenir le Roi des Pirates", "Protéger son équipage"), 2),
            new Question("De quelle couleur est l'éclair de Harry Potter sur le front ?",
                Arrays.asList("Croissant de lune", "Étoile", "Éclair en zigzag", "Serpent"), 2),
            new Question("Quel personnage de Dragon Ball est le rival de Son Goku ?",
                Arrays.asList("Freezer", "Cell", "Végéta", "Majin Boo"), 2),
            new Question("Dans quel anime apparaît le personnage Ichigo Kurosaki ?",
                Arrays.asList("Bleach", "Naruto", "One Piece", "Fairy Tail"), 0),
            new Question("Quel studio a créé les films Spirited Away et Mon Voisin Totoro ?",
                Arrays.asList("Pixar", "DreamWorks", "Studio Ghibli", "Toei Animation"), 2),
            new Question("Quel est le vrai nom de Spider-Man ?",
                Arrays.asList("Bruce Wayne", "Peter Parker", "Clark Kent", "Tony Stark"), 1),
            new Question("Dans Pokémon, comment s'appelle le rival de Sacha ?",
                Arrays.asList("Pierre", "Régis", "Gary", "Ondine"), 2),
            new Question("Combien de membres compte le groupe de héros Avengers original ?",
                Arrays.asList("4", "5", "6", "7"), 1),
            new Question("Quel est le prénom de la mère de Goku dans Dragon Ball ?",
                Arrays.asList("Panchy", "Gine", "Chi-Chi", "Bulma"), 1)
        );
    }

    public List<Question> getPopCultureMedium() {
        return Arrays.asList(
            new Question("Quel est le vrai nom de Light Yagami dans Death Note ?",
                Arrays.asList("L Lawliet", "Near", "Light Yagami est son vrai nom", "Kira"), 2),
            new Question("Dans Attack on Titan, qui est le Titan Colossal au début de la série ?",
                Arrays.asList("Reiner Braun", "Bertolt Hoover", "Eren Yeager", "Zeke Yeager"), 1),
            new Question("Dans Fullmetal Alchemist Brotherhood, quel est le péché ultime qu'Edward cherche à réparer ?",
                Arrays.asList("Avoir tué leur père", "Avoir transmué leur mère", "Avoir détruit la pierre philosophale", "Avoir trahi l'armée"), 1),
            new Question("Quelle est la technique signature de Naruto ?",
                Arrays.asList("Chidori", "Rasengan", "Amaterasu", "Susano'o"), 1),
            new Question("Dans One Punch Man, pourquoi Saitama est-il aussi puissant ?",
                Arrays.asList("Il est un extraterrestre", "Il a fait trop de musculation", "Il a un gène rare", "Il utilise une pierre du pouvoir"), 1),
            new Question("Quel est le nom du capitaine du Chapeau de Paille dans One Piece ?",
                Arrays.asList("Zoro", "Ace", "Luffy", "Shanks"), 2),
            new Question("Dans Demon Slayer, quel est le style de souffle de Tanjiro au début ?",
                Arrays.asList("Souffle de l'Eau", "Souffle du Soleil", "Souffle du Feu", "Souffle de la Bête"), 0),
            new Question("Quel personnage de Marvel peut manipuler le temps ?",
                Arrays.asList("Doctor Strange", "Thor", "Vision", "Iron Man"), 0),
            new Question("Dans Sword Art Online, comment s'appelle le jeu du premier arc ?",
                Arrays.asList("Alfheim Online", "Gun Gale Online", "Sword Art Online", "Ordinal Scale"), 2),
            new Question("Quel est le nom du titan de Eren dans AoT ?",
                Arrays.asList("Titan Cuirassé", "Titan Bestial", "Titan Assaillant", "Titan Colossal"), 2)
        );
    }

    public List<Question> getPopCultureHard() {
        return Arrays.asList(
            new Question("Dans Hunter x Hunter, quelle est la technique de Gon au niveau 'Jajanken' ?",
                Arrays.asList("Rock Paper Scissors", "Jajanken est son nom", "Nen Release", "Gyo"), 1),
            new Question("Combien d'épisodes compte le manga original de Dragon Ball Z (anime Toei) ?",
                Arrays.asList("245", "291", "291", "329"), 1),
            new Question("Dans Evangelion, quel est le numéro de l'Unité d'Asuka ?",
                Arrays.asList("00", "01", "02", "03"), 2),
            new Question("Quel mangaka a créé Berserk ?",
                Arrays.asList("Yoshihiro Togashi", "Kentaro Miura", "Hirohiko Araki", "Naoki Urasawa"), 1),
            new Question("Dans JoJo's Bizarre Adventure, quel est le Stand de Jotaro Kujo ?",
                Arrays.asList("Crazy Diamond", "Star Platinum", "The World", "King Crimson"), 1),
            new Question("En quelle année est sorti le premier film Marvel Cinematic Universe ?",
                Arrays.asList("2006", "2007", "2008", "2009"), 2),
            new Question("Dans Cowboy Bebop, quel est le vrai nom de Spike Spiegel avant qu'il change d'identité ?",
                Arrays.asList("Fearless", "Vicious", "Poundexter", "Il n'a pas d'autre nom"), 0),
            new Question("Quelle est la couleur du sang de Midoriya au début de My Hero Academia ?",
                Arrays.asList("Cette question n'a pas de sens", "Rouge", "Vert", "Bleu"), 1),
            new Question("Dans Re:Zero, combien de fois Subaru peut-il mourir avant de ne plus revenir ?",
                Arrays.asList("Il peut revenir à l'infini", "7 fois", "3 fois", "La limite n'est pas connue"), 0),
            new Question("Quel est le vrai prénom d'Armin dans Attack on Titan ?",
                Arrays.asList("Armin est son vrai prénom", "Armin Arlert", "Eren", "Bertolt"), 0)
        );
    }

    // ==================== SINGLETON ====================

    private static QuestionBank instance;

    public static QuestionBank getInstance() {
        if (instance == null) {
            instance = new QuestionBank();
        }
        return instance;
    }
}
