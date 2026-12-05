package com.example.genre_tree;

import com.example.genre_tree.model.Genre;
import com.example.genre_tree.model.Song;
import com.example.genre_tree.repository.GenreRepository;
import com.example.genre_tree.repository.SongRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            GenreRepository genreRepository,
            SongRepository songRepository) {

        return args -> {
            if (genreRepository.count() > 0 && songRepository.count() > 0) {
                return;
            }

            Genre music = createGenre(
        genreRepository,
        "Music",
        "The collection of organized sound and musical traditions.",
        1000,
        null
);
//parent genres
Genre blues = createGenre(
        genreRepository,
        "Blues",
        "A genre known for blue notes, expressive vocals, and improvisation.",
        1870,
        music
);

Genre folkAmericana = createGenre(
        genreRepository,
        "Folk and Americana",
        "Music based on folk traditions and American roots music.",
        1920,
        music
);

Genre classical = createGenre(
        genreRepository,
        "Classical",
        "Art music based on orchestral and compositional traditions.",
        1750,
        music
);

Genre jazz = createGenre(
        genreRepository,
        "Jazz",
        "A genre known for improvisation, swing, and complex harmonies.",
        1910,
        blues
);

Genre country = createGenre(
        genreRepository,
        "Country",
        "Music influenced by folk, blues, and Appalachian traditions.",
        1920,
        folkAmericana
);

Genre reggae = createGenre(
        genreRepository,
        "Reggae",
        "Jamaican music known for offbeat rhythms and strong bass lines.",
        1960,
        blues
);

Genre rbandsoul = createGenre(
        genreRepository,
        "R&B and Soul",
        "Music combining rhythm, blues, gospel, and expressive vocals.",
        1940,
        blues
);

Genre rock = createGenre(
        genreRepository,
        "Rock",
        "Guitar-based music influenced by blues and rhythm and blues.",
        1950,
        blues
);

Genre latin = createGenre(
        genreRepository,
        "Latin",
        "Music influenced by Latin American rhythms and traditions.",
        1940,
        folkAmericana
);

Genre pop = createGenre(
        genreRepository,
        "Pop",
        "Popular music with memorable melodies and broad appeal.",
        1950,
        rbandsoul
);

Genre hipHop = createGenre(
        genreRepository,
        "Hip-Hop",
        "Music based on rhythm, rap, sampling, and DJ culture.",
        1970,
        rbandsoul
);

Genre electronic = createGenre(
        genreRepository,
        "Electronic",
        "Music created primarily with electronic instruments and computers.",
        1970,
        pop
);

// Child genres and starter songs for each child genre.
// Each child receives three songs with ranking, artist, and release year.
Genre alternativeRock = createChildWithSongs(genreRepository, songRepository,
        "Alternative Rock", "Rock with independent and nontraditional influences.", 1980, rock,
        new String[][]{{"Smells Like Teen Spirit", "Nirvana", "1991"},
                {"Creep", "Radiohead", "1992"}, {"1979", "The Smashing Pumpkins", "1996"}});
Genre heavyMetal = createChildWithSongs(genreRepository, songRepository,
        "Heavy Metal", "Rock with heavy guitar riffs and amplified sound.", 1970, rock,
        new String[][]{{"Paranoid", "Black Sabbath", "1970"},
                {"Enter Sandman", "Metallica", "1991"}, {"Ace of Spades", "Motörhead", "1980"}});
createChildWithSongs(genreRepository, songRepository,
        "Punk Rock", "Fast, direct rock with an anti-establishment spirit.", 1970, rock,
        new String[][]{{"London Calling", "The Clash", "1979"},
                {"God Save the Queen", "Sex Pistols", "1977"}, {"Blitzkrieg Bop", "Ramones", "1976"}});

Genre bebop = createChildWithSongs(genreRepository, songRepository,
        "Bebop", "A fast and harmonically complex style of jazz.", 1940, jazz,
        new String[][]{{"Ornithology", "Charlie Parker", "1946"},
                {"A Night in Tunisia", "Dizzy Gillespie", "1946"}, {"Salt Peanuts", "Dizzy Gillespie", "1945"}});
Genre swing = createChildWithSongs(genreRepository, songRepository,
        "Swing", "Jazz with a strong rhythmic swing feel.", 1930, jazz,
        new String[][]{{"Sing, Sing, Sing", "Benny Goodman", "1936"},
                {"It Don't Mean a Thing", "Duke Ellington", "1931"}, {"In the Mood", "Glenn Miller", "1939"}});
createChildWithSongs(genreRepository, songRepository,
        "Cool Jazz", "A relaxed and subtle style of modern jazz.", 1950, jazz,
        new String[][]{{"Take Five", "Dave Brubeck", "1959"},
                {"Boplicity", "Miles Davis", "1949"}, {"Moon Dreams", "Miles Davis", "1950"}});

Genre house = createChildWithSongs(genreRepository, songRepository,
        "House", "Electronic dance music with a steady four-on-the-floor beat.", 1980, electronic,
        new String[][]{{"Your Love", "Frankie Knuckles", "1987"},
                {"Show Me Love", "Robin S.", "1993"}, {"Finally", "Kings of Tomorrow", "2000"}});
Genre techno = createChildWithSongs(genreRepository, songRepository,
        "Techno", "Electronic dance music based on repetitive synthesized rhythms.", 1980, electronic,
        new String[][]{{"Strings of Life", "Derrick May", "1987"},
                {"No UFO's", "Model 500", "1985"}, {"The Bells", "Jeff Mills", "1997"}});
createChildWithSongs(genreRepository, songRepository,
        "Trance", "Electronic music known for melodic lines and atmospheric builds.", 1990, electronic,
        new String[][]{{"For an Angel", "Paul van Dyk", "1998"},
                {"Children", "Robert Miles", "1995"}, {"Adagio for Strings", "William Orbit", "1999"}});

createChildWithSongs(genreRepository, songRepository,
        "Delta Blues", "Blues originating in the Mississippi Delta.", 1900, blues,
        new String[][]{{"Cross Road Blues", "Robert Johnson", "1936"},
                {"Dust My Broom", "Elmore James", "1951"}, {"Rollin' and Tumblin'", "Muddy Waters", "1950"}});
createChildWithSongs(genreRepository, songRepository,
        "Chicago Blues", "Urban electric blues associated with Chicago.", 1940, blues,
        new String[][]{{"Hoochie Coochie Man", "Muddy Waters", "1954"},
                {"Sweet Home Chicago", "Robert Johnson", "1936"}, {"Got My Mojo Working", "Muddy Waters", "1957"}});
createChildWithSongs(genreRepository, songRepository,
        "Piedmont Blues", "Fingerstyle blues from the American Southeast.", 1920, blues,
        new String[][]{{"Statesboro Blues", "Blind Willie McTell", "1928"},
                {"Diddie Wah Diddie", "Blind Blake", "1929"}, {"Make Me a Pallet on Your Floor", "Elizabeth Cotten", "1965"}});

createChildWithSongs(genreRepository, songRepository,
        "Traditional Folk", "Folk music passed through oral and community traditions.", 1900, folkAmericana,
        new String[][]{{"This Land Is Your Land", "Woody Guthrie", "1940"},
                {"If I Had a Hammer", "Pete Seeger", "1949"}, {"Where Have All the Flowers Gone", "Pete Seeger", "1955"}});
createChildWithSongs(genreRepository, songRepository,
        "Bluegrass", "Acoustic roots music featuring banjo, fiddle, and close harmony.", 1940, folkAmericana,
        new String[][]{{"Foggy Mountain Breakdown", "Earl Scruggs", "1949"},
                {"Uncle Pen", "Bill Monroe", "1950"}, {"Rocky Top", "The Osborne Brothers", "1967"}});
createChildWithSongs(genreRepository, songRepository,
        "Alt-Country", "Country music blended with rock and independent influences.", 1980, folkAmericana,
        new String[][]{{"The Way I Am", "Steve Earle", "1986"},
                {"Ain't Living Long Like This", "Waylon Jennings", "1979"}, {"The Road Goes on Forever", "Robert Earl Keen", "1989"}});

createChildWithSongs(genreRepository, songRepository,
        "Baroque", "Classical music from the seventeenth and early eighteenth centuries.", 1600, classical,
        new String[][]{{"The Four Seasons", "Antonio Vivaldi", "1725"},
                {"Brandenburg Concerto No. 3", "J.S. Bach", "1721"}, {"Canon in D", "Johann Pachelbel", "1680"}});
createChildWithSongs(genreRepository, songRepository,
        "Romantic", "Expressive nineteenth-century classical music.", 1800, classical,
        new String[][]{{"Symphony No. 9", "Ludwig van Beethoven", "1824"},
                {"Swan Lake", "Pyotr Ilyich Tchaikovsky", "1876"}, {"Nocturne Op. 9 No. 2", "Frédéric Chopin", "1832"}});
createChildWithSongs(genreRepository, songRepository,
        "Impressionist Classical", "Classical music focused on color, atmosphere, and tone.", 1890, classical,
        new String[][]{{"Clair de Lune", "Claude Debussy", "1905"},
                {"La Mer", "Claude Debussy", "1905"}, {"Ravel: Boléro", "Maurice Ravel", "1928"}});

createChildWithSongs(genreRepository, songRepository,
        "Honky Tonk", "Country music centered on piano, steel guitar, and heartbreak songs.", 1940, country,
        new String[][]{{"Honky Tonk Blues", "Hank Williams", "1952"},
                {"Walking the Floor Over You", "Ernest Tubb", "1941"}, {"There Stands the Glass", "Webb Pierce", "1953"}});
createChildWithSongs(genreRepository, songRepository,
        "Outlaw Country", "Country music associated with independent and anti-establishment artists.", 1970, country,
        new String[][]{{"Mammas Don't Let Your Babies Grow Up to Be Cowboys", "Waylon Jennings", "1978"},
                {"Family Tradition", "Hank Williams Jr.", "1979"}, {"Luckenbach, Texas", "Waylon Jennings", "1977"}});
createChildWithSongs(genreRepository, songRepository,
        "Contemporary Country", "Modern country music combining traditional and popular styles.", 1990, country,
        new String[][]{{"The Dance", "Garth Brooks", "1989"},
                {"Man! I Feel Like a Woman!", "Shania Twain", "1997"}, {"Before He Cheats", "Carrie Underwood", "2005"}});

createChildWithSongs(genreRepository, songRepository,
        "Roots Reggae", "Reggae focused on spirituality, culture, and social consciousness.", 1970, reggae,
        new String[][]{{"One Love", "Bob Marley", "1977"},
                {"Redemption Song", "Bob Marley", "1980"}, {"Satta Massagana", "The Abyssinians", "1969"}});
createChildWithSongs(genreRepository, songRepository,
        "Dub", "Reggae built around instrumental versions, echoes, and studio effects.", 1970, reggae,
        new String[][]{{"King Tubby Meets Rockers Uptown", "Augustus Pablo", "1976"},
                {"Chase the Devil", "Lee Scratch Perry", "1976"}, {"Dub of the Roots", "Scientist", "1980"}});
createChildWithSongs(genreRepository, songRepository,
        "Dancehall", "Jamaican music with rhythmic vocals and dance-focused production.", 1980, reggae,
        new String[][]{{"Bam Bam", "Sister Nancy", "1982"},
                {"Murder She Wrote", "Chaka Demus & Pliers", "1992"}, {"Welcome to Jamrock", "Damian Marley", "2005"}});

createChildWithSongs(genreRepository, songRepository,
        "Motown", "Soul and R&B associated with the Motown record label.", 1960, rbandsoul,
        new String[][]{{"My Girl", "The Temptations", "1964"},
                {"Dancing in the Street", "Martha and the Vandellas", "1964"}, {"Ain't Too Proud to Beg", "The Temptations", "1966"}});
createChildWithSongs(genreRepository, songRepository,
        "Contemporary R&B", "Modern R&B combining soul vocals with pop and hip-hop production.", 1980, rbandsoul,
        new String[][]{{"No Scrubs", "TLC", "1999"},
                {"Return of the Mack", "Mark Morrison", "1996"}, {"We Belong Together", "Mariah Carey", "2005"}});
createChildWithSongs(genreRepository, songRepository,
        "Neo-Soul", "Modern soul music with jazz, funk, and hip-hop influences.", 1990, rbandsoul,
        new String[][]{{"On & On", "Erykah Badu", "1997"},
                {"Untitled (How Does It Feel)", "D'Angelo", "2000"}, {"Golden", "Jill Scott", "2004"}});

createChildWithSongs(genreRepository, songRepository,
        "Salsa", "Latin dance music combining Caribbean rhythms and ensemble arrangements.", 1960, latin,
        new String[][]{{"Pedro Navaja", "Willie Colón", "1978"},
                {"El Cantante", "Héctor Lavoe", "1978"}, {"Quimbara", "Celia Cruz", "1974"}});
createChildWithSongs(genreRepository, songRepository,
        "Reggaeton", "Latin urban music built around the dembow rhythm.", 1990, latin,
        new String[][]{{"Gasolina", "Daddy Yankee", "2004"},
                {"Dile", "Don Omar", "2003"}, {"Danza Kuduro", "Don Omar", "2010"}});
createChildWithSongs(genreRepository, songRepository,
        "Bachata", "Dominican guitar music with romantic lyrics and syncopated rhythm.", 1960, latin,
        new String[][]{{"Obsesión", "Aventura", "2002"},
                {"Bachata en Fukuoka", "Juan Luis Guerra", "2010"}, {"Propuesta Indecente", "Romeo Santos", "2013"}});

createChildWithSongs(genreRepository, songRepository,
        "Dance Pop", "Pop music designed around danceable rhythms and hooks.", 1980, pop,
        new String[][]{{"Dancing on My Own", "Robyn", "2010"},
                {"...Baby One More Time", "Britney Spears", "1998"}, {"Since U Been Gone", "Kelly Clarkson", "2004"}});
createChildWithSongs(genreRepository, songRepository,
        "Synth-pop", "Pop music built around synthesizers and electronic textures.", 1980, pop,
        new String[][]{{"Take on Me", "a-ha", "1985"},
                {"Sweet Dreams", "Eurythmics", "1983"}, {"Enjoy the Silence", "Depeche Mode", "1990"}});
createChildWithSongs(genreRepository, songRepository,
        "K-pop", "South Korean popular music combining pop, hip-hop, R&B, and dance.", 1990, pop,
        new String[][]{{"Gangnam Style", "PSY", "2012"},
                {"Dynamite", "BTS", "2020"}, {"Gee", "Girls' Generation", "2009"}});

createChildWithSongs(genreRepository, songRepository,
        "East Coast Hip-Hop", "Hip-hop associated with the New York and East Coast scene.", 1980, hipHop,
        new String[][]{{"Juicy", "The Notorious B.I.G.", "1994"},
                {"C.R.E.A.M.", "Wu-Tang Clan", "1993"}, {"The Message", "Grandmaster Flash", "1982"}});
createChildWithSongs(genreRepository, songRepository,
        "West Coast Hip-Hop", "Hip-hop associated with California and the West Coast scene.", 1980, hipHop,
        new String[][]{{"Nuthin' but a 'G' Thang", "Dr. Dre", "1992"},
                {"California Love", "2Pac", "1995"}, {"Straight Outta Compton", "N.W.A", "1988"}});
createChildWithSongs(genreRepository, songRepository,
        "Trap", "Hip-hop featuring heavy bass, hi-hats, and layered production.", 2000, hipHop,
        new String[][]{{"Trap Queen", "Fetty Wap", "2014"},
                {"Mask Off", "Future", "2017"}, {"Bad and Boujee", "Migos", "2016"}});


            addSong(songRepository, "Bohemian Rhapsody", "Queen", 1, 1975, rock);
            addSong(songRepository, "Stairway to Heaven", "Led Zeppelin", 2, 1971, rock);
            addSong(songRepository, "Hotel California", "Eagles", 3, 1976, rock);
            addSong(songRepository, "Smells Like Teen Spirit", "Nirvana", 4, 1991, rock);
            addSong(songRepository, "Sweet Child o' Mine", "Guns N' Roses", 5, 1987, rock);
            addSong(songRepository, "Imagine", "John Lennon", 6, 1971, rock);
            addSong(songRepository, "Dream On", "Aerosmith", 7, 1973, rock);
            addSong(songRepository, "Free Fallin'", "Tom Petty", 8, 1989, rock);
            addSong(songRepository, "Back in Black", "AC/DC", 9, 1980, rock);
            addSong(songRepository, "Purple Haze", "Jimi Hendrix", 10, 1967, rock);

            addSong(songRepository, "Take Five", "Dave Brubeck", 1, 1959, jazz);
            addSong(songRepository, "So What", "Miles Davis", 2, 1959, jazz);
            addSong(songRepository, "My Favorite Things", "John Coltrane", 3, 1961, jazz);
            addSong(songRepository, "What a Wonderful World", "Louis Armstrong", 4, 1967, jazz);
            addSong(songRepository, "Feeling Good", "Nina Simone", 5, 1965, jazz);
            addSong(songRepository, "Sing, Sing, Sing", "Benny Goodman", 6, 1936, jazz);
            addSong(songRepository, "Round Midnight", "Thelonious Monk", 7, 1944, jazz);
            addSong(songRepository, "In a Sentimental Mood", "Duke Ellington", 8, 1935, jazz);
            addSong(songRepository, "Birdland", "Weather Report", 9, 1977, jazz);
            addSong(songRepository, "A Love Supreme", "John Coltrane", 10, 1965, jazz);

            addSong(songRepository, "Lose Yourself", "Eminem", 1, 2002, hipHop);
            addSong(songRepository, "Juicy", "The Notorious B.I.G.", 2, 1994, hipHop);
            addSong(songRepository, "Nuthin' but a 'G' Thang", "Dr. Dre", 3, 1992, hipHop);
            addSong(songRepository, "Alright", "Kendrick Lamar", 4, 2015, hipHop);
            addSong(songRepository, "Rapper's Delight", "The Sugarhill Gang", 5, 1979, hipHop);
            addSong(songRepository, "C.R.E.A.M.", "Wu-Tang Clan", 6, 1993, hipHop);
            addSong(songRepository, "Changes", "2Pac", 7, 1998, hipHop);
            addSong(songRepository, "Ms. Jackson", "Outkast", 8, 2000, hipHop);
            addSong(songRepository, "HUMBLE.", "Kendrick Lamar", 9, 2017, hipHop);
            addSong(songRepository, "Scenario", "A Tribe Called Quest", 10, 1991, hipHop);

            addSong(songRepository, "One More Time", "Daft Punk", 1, 2000, electronic);
            addSong(songRepository, "Windowlicker", "Aphex Twin", 2, 1999, electronic);
            addSong(songRepository, "Born Slippy", "Underworld", 3, 1995, electronic);
            addSong(songRepository, "Blue Monday", "New Order", 4, 1983, electronic);
            addSong(songRepository, "Insomnia", "Faithless", 5, 1995, electronic);
            addSong(songRepository, "Strobe", "Deadmau5", 6, 2009, electronic);
            addSong(songRepository, "Firestarter", "The Prodigy", 7, 1996, electronic);
            addSong(songRepository, "Porcelain", "Moby", 8, 1999, electronic);
            addSong(songRepository, "Around the World", "Daft Punk", 9, 1997, electronic);
            addSong(songRepository, "Hey Boy Hey Girl", "The Chemical Brothers", 10, 1999, electronic);

            addSong(songRepository, "Billie Jean", "Michael Jackson", 1, 1982, pop);
            addSong(songRepository, "Like a Prayer", "Madonna", 2, 1989, pop);
            addSong(songRepository, "Thriller", "Michael Jackson", 3, 1982, pop);
            addSong(songRepository, "Toxic", "Britney Spears", 4, 2003, pop);
            addSong(songRepository, "Rolling in the Deep", "Adele", 5, 2010, pop);
            addSong(songRepository, "Blinding Lights", "The Weeknd", 6, 2019, pop);
            addSong(songRepository, "Poker Face", "Lady Gaga", 7, 2008, pop);
            addSong(songRepository, "Bad Romance", "Lady Gaga", 8, 2009, pop);
            addSong(songRepository, "Shape of You", "Ed Sheeran", 9, 2017, pop);
            addSong(songRepository, "Uptown Funk", "Mark Ronson ft. Bruno Mars", 10, 2014, pop);

            addSong(songRepository, "He Stopped Loving Her Today", "George Jones", 1, 1980, country);
            addSong(songRepository, "Jolene", "Dolly Parton", 2, 1973, country);
            addSong(songRepository, "Crazy", "Patsy Cline", 3, 1961, country);
            addSong(songRepository, "I Walk the Line", "Johnny Cash", 4, 1956, country);
            addSong(songRepository, "Your Cheatin' Heart", "Hank Williams", 5, 1953, country);
            addSong(songRepository, "Ring of Fire", "Johnny Cash", 6, 1963, country);
            addSong(songRepository, "Stand By Your Man", "Tammy Wynette", 7, 1968, country);
            addSong(songRepository, "Coal Miner's Daughter", "Loretta Lynn", 8, 1970, country);
            addSong(songRepository, "Friends in Low Places", "Garth Brooks", 9, 1990, country);
            addSong(songRepository, "Take Me Home, Country Roads", "John Denver", 10, 1971, country);

            addSong(songRepository, "The Thrill Is Gone", "B.B. King", 1, 1969, blues);
            addSong(songRepository, "Cross Road Blues", "Robert Johnson", 2, 1936, blues);
            addSong(songRepository, "Hoochie Coochie Man", "Muddy Waters", 3, 1954, blues);
            addSong(songRepository, "Stormy Monday", "T-Bone Walker", 4, 1947, blues);
            addSong(songRepository, "Sweet Home Chicago", "Robert Johnson", 5, 1936, blues);
            addSong(songRepository, "Born Under A Bad Sign", "Albert King", 6, 1967, blues);
            addSong(songRepository, "Smokestack Lightnin'", "Howlin' Wolf", 7, 1956, blues);
            addSong(songRepository, "Dust My Broom", "Elmore James", 8, 1951, blues);
            addSong(songRepository, "I'd Rather Go Blind", "Etta James", 9, 1967, blues);
            addSong(songRepository, "Mannish Boy", "Muddy Waters", 10, 1955, blues);

            addSong(songRepository, "Symphony No. 9", "Ludwig van Beethoven", 1, 1824, classical);
            addSong(songRepository, "Eine kleine Nachtmusik", "Wolfgang Amadeus Mozart", 2, 1787, classical);
            addSong(songRepository, "Clair de Lune", "Claude Debussy", 3, 1905, classical);
            addSong(songRepository, "The Four Seasons", "Antonio Vivaldi", 4, 1725, classical);
            addSong(songRepository, "Moonlight Sonata", "Ludwig van Beethoven", 5, 1801, classical);
            addSong(songRepository, "Fur Elise", "Ludwig van Beethoven", 6, 1810, classical);
            addSong(songRepository, "Canon in D", "Johann Pachelbel", 7, 1680, classical);
            addSong(songRepository, "The Blue Danube", "Johann Strauss II", 8, 1866, classical);
            addSong(songRepository, "Ride of the Valkyries", "Richard Wagner", 9, 1856, classical);
            addSong(songRepository, "1812 Overture", "Pyotr Ilyich Tchaikovsky", 10, 1880, classical);

            addSong(songRepository, "This Land Is Your Land", "Woody Guthrie", 1, 1940, folkAmericana);
            addSong(songRepository, "Blowin' in the Wind", "Bob Dylan", 2, 1963,folkAmericana);
            addSong(songRepository, "The Times They Are A-Changin'", "Bob Dylan", 3, 1964, folkAmericana);
            addSong(songRepository, "Me and Bobbie McGee", "Kris Kristofferson", 4, 1969, folkAmericana);
            addSong(songRepository, "Angel from Montgomery", "John Prine", 5, 1971, folkAmericana);
            addSong(songRepository, "Take Me Home, Country Roads", "John Denver", 6, 1971, folkAmericana);
            addSong(songRepository, "The Weight", "The Band", 7, 1968, folkAmericana);
            addSong(songRepository, "City of New Orleans", "Steve Goodman", 8, 1971, folkAmericana);
            addSong(songRepository, "Coat of Many Colors", "Dolly Parton", 9, 1971, folkAmericana);
            addSong(songRepository, "If I Had a Hammer", "Pete Seeger", 10, 1949, folkAmericana);

        addSong(songRepository, "Besame Mucho", "Consuelo Velazquez", 1, 1940, latin);
        addSong(songRepository, "La Bamba", "Ritchie Valens", 2, 1958, latin);
        addSong(songRepository, "Volver, Volver", "Vicente Fernández", 3, 1972, latin);
        addSong(songRepository, "Oye Como Va", "Tito Puente", 4, 1963, latin);
        addSong(songRepository, "Conga", "Gloria Estefan and Miami Sound Machine", 5, 1985, latin);
        addSong(songRepository, "Despacito", "Luis Fonsi ft. Daddy Yankee", 6, 2017, latin);
        addSong(songRepository, "Livin' la Vida Loca", "Ricky Martin", 7, 1999, latin);
        addSong(songRepository, "Gasolina", "Daddy Yankee", 8, 2004, latin);
        addSong(songRepository, "Amor Prohibido", "Selena", 9, 1994, latin);
        addSong(songRepository, "Bailando", "Enrique Iglesias", 10, 2014, latin);

        addSong(songRepository, "One Love", "Bob Marley", 1, 1977, reggae);
        addSong(songRepository, "No Woman, No Cry", "Bob Marley", 2, 1974, reggae);
        addSong(songRepository, "Redemption Song", "Bob Marley", 3, 1980, reggae);
        addSong(songRepository, "Three Little Birds", "Bob Marley", 4, 1977, reggae);
        addSong(songRepository, "The Harder They Come", "Jimmy Cliff", 5, 1972, reggae);
        addSong(songRepository, "Many Rivers to Cross", "Jimmy Cliff", 6, 1969, reggae);
        addSong(songRepository, "Israelites", "Desmond Dekker & The Aces", 7, 1968, reggae);
        addSong(songRepository, "54-46 That's My Number", "Toots and the Maytals", 8, 1968, reggae);
        addSong(songRepository, "Legalize It", "Peter Tosh", 9, 1976, reggae);
        addSong(songRepository, "Bam Bam", "Sister Nancy", 10, 1982, reggae);

        addSong(songRepository, "What's Going On", "Marvin Gaye", 1, 1971, rbandsoul);
        addSong(songRepository, "Respect", "Aretha Franklin", 2, 1967, rbandsoul);
        addSong(songRepository, "A Change Is Gonna Come", "Sam Cooke", 3, 1964, rbandsoul);
        addSong(songRepository, "Let's Stay Together", "Al Green", 4, 1972, rbandsoul);
        addSong(songRepository, "I Heard It Through the Grapevine", "Marvin Gaye", 5, 1968, rbandsoul);
        addSong(songRepository, "Superstition", "Stevie Wonder", 6, 1972, rbandsoul);
        addSong(songRepository, "At Last", "Etta James", 7, 1960, rbandsoul);
        addSong(songRepository, "My Girl", "The Temptations", 8, 1964, rbandsoul);
        addSong(songRepository, "(You Make Me Feel Like) A Natural Woman", "Aretha Franklin", 9, 1967, rbandsoul);
        addSong(songRepository, "Aint No Mountain High Enough", "Marvin Gaye", 10, 1967, rbandsoul);
        };
    }

    private void addSong(
            SongRepository songRepository,
            String title,
            String artist,
            int ranking,
            int releaseYear,
            Genre genre) {

        songRepository.save(
                new Song(title, artist, ranking, releaseYear, genre)
        );
    }

    private Genre createChildWithSongs(
            GenreRepository genreRepository,
            SongRepository songRepository,
            String name,
            String description,
            int originYear,
            Genre parent,
            String[][] songs) {

        Genre child = createGenre(
                genreRepository,
                name,
                description,
                originYear,
                parent
        );

        for (int index = 0; index < songs.length; index++) {
            addSong(
                    songRepository,
                    songs[index][0],
                    songs[index][1],
                    index + 1,
                    Integer.parseInt(songs[index][2]),
                    child
            );
        }

        return child;
    }

    private Genre createGenre(
            GenreRepository genreRepository,
            String name,
            String description,
            int originYear,
            Genre parent) {

        Genre genre = genreRepository.findByName(name)
                .orElseGet(() -> new Genre(name, description, originYear));
        genre.setDescription(description);
        genre.setOriginYear(originYear);
        genre.setParent(parent);

        return genreRepository.save(genre);
    }

}
