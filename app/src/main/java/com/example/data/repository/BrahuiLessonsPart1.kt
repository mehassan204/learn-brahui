package com.example.data.repository

import com.example.data.model.LessonPhrase
import com.example.data.model.LessonUnit
import com.example.data.model.QuizOption
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType

val lessonsPart1: List<LessonUnit> = listOf(
    // Unit 1: The Indefinite Article "As"
    LessonUnit(
        id = "unit_1_articles",
        unitNumber = 1,
        title = "Indefinite Article 'As'",
        titleArabic = "حرفِ تنکیر 'اس'",
        subtitle = "How Brahui uses the suffix '-as' for 'a' or 'an'",
        iconName = "menu_book",
        summary = "In Brahui, the suffix '-as' attached to a noun serves as the indefinite article equivalent to English 'a' or 'an'.",
        phrases = listOf(
            LessonPhrase("p1_1", "Bandagh", "بندغ", "Man / Human being", "The base noun without an article.", "Buhn-duhgh"),
            LessonPhrase("p1_2", "Bandaghas", "بندغس", "A man", "Suffix '-as' added to denote 'a man'.", "Buhn-duh-ghuhs"),
            LessonPhrase("p1_3", "Kitaab", "کتاب", "Book", "The base noun 'book'.", "Kee-taab"),
            LessonPhrase("p1_4", "Kitaabas", "کتابس", "A book", "Noun with indefinite article suffix '-as'.", "Kee-taa-buhs")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q1_1",
                question = "How do you say 'A book' in Brahui using the indefinite article?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Kitaabas", true),
                    QuizOption("o2", "Kitaab", false),
                    QuizOption("o3", "Bandagh", false),
                    QuizOption("o4", "Bandaghas", false)
                ),
                explanation = "Adding '-as' to 'Kitaab' gives 'Kitaabas' (A book)."
            ),
            QuizQuestion(
                id = "q1_2",
                question = "What does the suffix '-as' signify in 'Bandaghas'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Indefinite article ('a' / 'an')", true),
                    QuizOption("o2", "Plural marker", false),
                    QuizOption("o3", "Past tense", false),
                    QuizOption("o4", "Question tag", false)
                ),
                explanation = "'-as' is the indefinite article in Brahui, making Bandagh (man) into Bandaghas (a man)."
            )
        )
    ),

    // Unit 2: Inflected Article & Case Endings
    LessonUnit(
        id = "unit_2_inflected_articles",
        unitNumber = 2,
        title = "Article Base for Inflexion",
        titleArabic = "حالت و اعراب نا بنداو",
        subtitle = "Case endings following the indefinite base '-as'",
        iconName = "alt_route",
        summary = "The suffix '-as' can also form an indefinite base for inflection, with case endings like dative '-ē' and genitive '-éna' following it.",
        phrases = listOf(
            LessonPhrase("p2_1", "Bandaghas ē", "بندغسے", "To a man", "Dative case ending '-ē' attached to indefinite base 'Bandaghas'.", "Buhn-duh-ghuhs ay"),
            LessonPhrase("p2_2", "Bandaghaséna", "بندغسینہ", "Of a man", "Genitive case ending '-éna' attached to indefinite base.", "Buhn-duh-ghuh-say-nah"),
            LessonPhrase("p2_3", "Pátas much kah", "پاتس مچ کہ", "Collect some wood", "'Pát' (wood) + '-as' = 'some wood'.", "Paa-tuhs mooch kuh"),
            LessonPhrase("p2_4", "Iraghas bisūn", "ارغس بسون", "Let us prepare some food", "'Iragh' (food/bread) + '-as' = 'some food'.", "Ee-ruh-ghuhs bee-soon")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q2_1",
                question = "How do you say 'To a man' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Bandaghas ē", true),
                    QuizOption("o2", "Bandaghaséna", false),
                    QuizOption("o3", "Bandagh", false),
                    QuizOption("o4", "Kitaabas", false)
                ),
                explanation = "'Bandaghas ē' combines the indefinite base 'Bandaghas' with the dative ending 'ē'."
            ),
            QuizQuestion(
                id = "q2_2",
                question = "What does 'Bandaghaséna' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Of a man", true),
                    QuizOption("o2", "To a man", false),
                    QuizOption("o3", "With a man", false),
                    QuizOption("o4", "A man", false)
                ),
                explanation = "The genitive suffix '-éna' marks possession: 'Of a man'."
            )
        )
    ),

    // Unit 3: Indefinite "Some, Any & Tracks"
    LessonUnit(
        id = "unit_3_indefinite_usage",
        unitNumber = 3,
        title = "Article as 'Some' or 'Any'",
        titleArabic = "گڑاس، ہچ و نشان",
        subtitle = "Using '-as' to express 'some', 'any', or 'what sort of'",
        iconName = "search",
        summary = "Beyond 'a/an', '-as' conveys 'some', 'any', or 'what sort of' in colloquial Brahui sentences.",
        phrases = listOf(
            LessonPhrase("p3_1", "Randas", "رندس", "Any tracks / trace", "'Rand' (track/footprint) with indefinite suffix '-as'.", "Ruhn-duhs"),
            LessonPhrase("p3_2", "Shera nā randas", "شیر نا رندس", "Any tracks of a tiger", "'Sher' = tiger, 'nā' = of, 'randas' = any tracks.", "Shay-ruh nah ruhn-duhs"),
            LessonPhrase("p3_3", "Ni dáre shera nā randas khananus?", "نی دارے شیر نا رندس خننس؟", "Have you seen any tracks of a tiger here?", "Colloquial inquiry from the grammar text.", "Nee dah-ray shay-ruh nah ruhn-duhs khuh-nuh-noos?")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q3_1",
                question = "In 'Shera nā randas', what does 'randas' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Any tracks / footprint", true),
                    QuizOption("o2", "Tiger's tail", false),
                    QuizOption("o3", "A tiger", false),
                    QuizOption("o4", "A tree", false)
                ),
                explanation = "'Rand' means track or footprint; '-as' makes it 'any tracks'."
            ),
            QuizQuestion(
                id = "q3_2",
                question = "Translate 'Sher' (شیر) in Brahui:",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Tiger / Lion", true),
                    QuizOption("o2", "Sheep", false),
                    QuizOption("o3", "Horse", false),
                    QuizOption("o4", "Camel", false)
                ),
                explanation = "'Sher' means tiger or lion."
            )
        )
    ),

    // Unit 4: Bride, Groom & Marriage
    LessonUnit(
        id = "unit_4_bride_groom",
        unitNumber = 4,
        title = "Bride, Groom & Marriage",
        titleArabic = "برام، دشتار و برامی",
        subtitle = "Essential nouns for wedding ceremonies and newly-weds",
        iconName = "favorite",
        summary = "Learn the specific Brahui terms for brides, bridegrooms, betrothal, and wedding celebrations.",
        phrases = listOf(
            LessonPhrase("p4_1", "Dishtár", "دشتار", "Bride / Betrothed girl", "Brahui noun denoting a bride.", "Deesh-taar"),
            LessonPhrase("p4_2", "Barami", "برامی", "Bridegroom", "The groom in a wedding.", "Buh-rah-mee"),
            LessonPhrase("p4_3", "Masir", "مسڑ", "Girl / Daughter", "Young woman or daughter.", "Muh-seer"),
            LessonPhrase("p4_4", "Barám", "برام", "Marriage / Wedding", "Wedding celebration.", "Buh-raam"),
            LessonPhrase("p4_5", "Sáng kanning", "سانگ کننگ", "To betroth / engage", "Traditional betrothal action.", "Saang kahn-neeng")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q4_1",
                question = "What is the Brahui word for 'Bride'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Dishtár", true),
                    QuizOption("o2", "Barami", false),
                    QuizOption("o3", "Masir", false),
                    QuizOption("o4", "Lumma", false)
                ),
                explanation = "'Dishtár' (دشتار) is the Brahui word for bride."
            ),
            QuizQuestion(
                id = "q4_2",
                question = "What does 'Barami' (برامی) mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Bridegroom", true),
                    QuizOption("o2", "Bride", false),
                    QuizOption("o3", "Uncle", false),
                    QuizOption("o4", "Friend", false)
                ),
                explanation = "'Barami' is the bridegroom."
            )
        )
    ),

    // Unit 5: Core Family & Gender
    LessonUnit(
        id = "unit_5_core_family",
        unitNumber = 5,
        title = "Core Family & Gender Terms",
        titleArabic = "باوہ، لمہ و زابل",
        subtitle = "Distinctions between male, female, father, and mother",
        iconName = "group",
        summary = "Master foundational nouns for men, women, fathers, and mothers.",
        phrases = listOf(
            LessonPhrase("p5_1", "Narina", "نرینہ", "Man / Male human", "Male person.", "Nuh-ree-nah"),
            LessonPhrase("p5_2", "Zaifa / Auwrat", "ضعیفہ / عورت", "Woman / Female human", "Female person or wife.", "Zuh-ee-fah"),
            LessonPhrase("p5_3", "Bava", "باوہ", "Father", "Father / paternal elder.", "Buh-vah"),
            LessonPhrase("p5_4", "Lumma", "لمہ", "Mother", "Mother.", "Loom-mah"),
            LessonPhrase("p5_5", "Bandagh", "بندغ", "Human being / Person", "Human individual.", "Buhn-duhgh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q5_1",
                question = "What is 'Narina' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Man / Male", true),
                    QuizOption("o2", "Woman", false),
                    QuizOption("o3", "Father", false),
                    QuizOption("o4", "Mother", false)
                ),
                explanation = "'Narina' denotes a man or male human."
            ),
            QuizQuestion(
                id = "q5_2",
                question = "Which word represents 'Mother'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Lumma", true),
                    QuizOption("o2", "Bava", false),
                    QuizOption("o3", "Zaifa", false),
                    QuizOption("o4", "Masir", false)
                ),
                explanation = "'Lumma' (لمہ) is the Brahui word for mother."
            )
        )
    ),

    // Unit 6: Siblings, Children & Grandchildren
    LessonUnit(
        id = "unit_6_siblings_children",
        unitNumber = 6,
        title = "Children & Siblings",
        titleArabic = "مار، مسڑ، ایلم و نواسہ",
        subtitle = "Sons, daughters, brothers, and grandchildren",
        iconName = "child_care",
        summary = "Learn words for brothers, sisters, sons, daughters, and grandchildren.",
        phrases = listOf(
            LessonPhrase("p6_1", "Mar", "مار", "Son", "Son / male offspring.", "Mahr"),
            LessonPhrase("p6_2", "Masir", "مسڑ", "Daughter / Girl", "Daughter or young female.", "Muh-seer"),
            LessonPhrase("p6_3", "Eilum", "ایلم", "Brother", "Brother (also greeting for close male peer).", "Ay-loom"),
            LessonPhrase("p6_4", "Nowasa", "نواسہ", "Grandson / Grandchild", "Child of one's son or daughter.", "Noh-vah-sah")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q6_1",
                question = "What is 'Mar' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Son", true),
                    QuizOption("o2", "Brother", false),
                    QuizOption("o3", "Uncle", false),
                    QuizOption("o4", "Father", false)
                ),
                explanation = "'Mar' (مار) means son."
            ),
            QuizQuestion(
                id = "q6_2",
                question = "How do you say 'Brother' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Eilum", true),
                    QuizOption("o2", "Mar", false),
                    QuizOption("o3", "Masir", false),
                    QuizOption("o4", "Nowasa", false)
                ),
                explanation = "'Eilum' (ایلم) means brother."
            )
        )
    ),

    // Unit 7: Spouses, Uncles & Friends
    LessonUnit(
        id = "unit_7_spouses_friends",
        unitNumber = 7,
        title = "Spouses, Uncles & Friends",
        titleArabic = "ارغ، ضعیفہ، کاکا و دوست",
        subtitle = "Husband, wife, uncle, and friend",
        iconName = "handshake",
        summary = "Expand your kinship circle with terms for husband, wife, maternal/paternal uncles, and close companions.",
        phrases = listOf(
            LessonPhrase("p7_1", "Arih / Arigh", "ارغ", "Husband", "Husband or spouse.", "Ah-reekh"),
            LessonPhrase("p7_2", "Zaifa", "ضعیفہ", "Wife / Woman", "Wife in marital context.", "Zuh-ee-fah"),
            LessonPhrase("p7_3", "Kaka / Mama", "کاکا / ماما", "Uncle (Paternal / Maternal)", "Paternal or maternal uncle.", "Kah-kah / Mah-mah"),
            LessonPhrase("p7_4", "Dost / Sangat", "دوست / سنگت", "Friend / Companion", "Trusted partner or comrade.", "Dohst / Suhn-guht")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q7_1",
                question = "What does 'Arih' or 'Arigh' mean in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Husband", true),
                    QuizOption("o2", "Son", false),
                    QuizOption("o3", "Father", false),
                    QuizOption("o4", "Friend", false)
                ),
                explanation = "'Arih' or 'Arigh' means husband."
            ),
            QuizQuestion(
                id = "q7_2",
                question = "Which Brahui word means 'Friend' or 'Companion'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Sangat / Dost", true),
                    QuizOption("o2", "Bandagh", false),
                    QuizOption("o3", "Barami", false),
                    QuizOption("o4", "Dishtár", false)
                ),
                explanation = "'Sangat' and 'Dost' denote friend or companion."
            )
        )
    ),

    // Unit 8: Horses, Mares & Foals
    LessonUnit(
        id = "unit_8_horses",
        unitNumber = 8,
        title = "Horses, Mares & Foals",
        titleArabic = "ہلّی، مادیان و کرّہ",
        subtitle = "Equestrian terminology in Brahui culture",
        iconName = "pets",
        summary = "Horses hold deep cultural prestige in Balochistan. Learn specific terms for horse, mare, foal, and stallion.",
        phrases = listOf(
            LessonPhrase("p8_1", "Hullí", "ہلّی", "Horse (general)", "Generic term for horse.", "Hool-lee"),
            LessonPhrase("p8_2", "Mádián", "مادیان", "Mare (female horse)", "Female horse.", "Mah-dee-aan"),
            LessonPhrase("p8_3", "Kurrah", "کرّہ", "Foal (young horse)", "Young horse offspring.", "Koor-ruh"),
            LessonPhrase("p8_4", "Naryán", "نریان", "Stallion / Male horse", "Male horse.", "Nahr-yaan")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q8_1",
                question = "What is a 'Mádián' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Mare (female horse)", true),
                    QuizOption("o2", "Camel", false),
                    QuizOption("o3", "Sheep", false),
                    QuizOption("o4", "Donkey", false)
                ),
                explanation = "'Mádián' is the specific word for a mare."
            ),
            QuizQuestion(
                id = "q8_2",
                question = "What is a young horse called in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Kurrah", true),
                    QuizOption("o2", "Hullí", false),
                    QuizOption("o3", "Hirr", false),
                    QuizOption("o4", "Sor", false)
                ),
                explanation = "'Kurrah' is a foal."
            )
        )
    ),

    // Unit 9: Camels & Desert Caravans
    LessonUnit(
        id = "unit_9_camels",
        unitNumber = 9,
        title = "Camels & Desert Herds",
        titleArabic = "ہُچ، لوک، داچی و ہرّ",
        subtitle = "Male, female, and calf camel distinctions",
        iconName = "terrain",
        summary = "Brahui has precise terms for camels, vital for transhumance in the Chagai and Kalat deserts.",
        phrases = listOf(
            LessonPhrase("p9_1", "Huch", "ہُچ", "Camel (male or female)", "General camel term.", "Hooch"),
            LessonPhrase("p9_2", "Lok", "لوک", "Male camel", "Adult male camel.", "Lohk"),
            LessonPhrase("p9_3", "Dachi", "داچی", "Female camel", "Female milk or breeding camel.", "Dah-chee"),
            LessonPhrase("p9_4", "Hirr", "ہرّ", "Camel calf", "Young baby camel.", "Heerr")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q9_1",
                question = "What is a female camel called in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Dachi", true),
                    QuizOption("o2", "Lok", false),
                    QuizOption("o3", "Hirr", false),
                    QuizOption("o4", "Huch", false)
                ),
                explanation = "'Dachi' is a female camel."
            ),
            QuizQuestion(
                id = "q9_2",
                question = "What is 'Lok' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Male camel", true),
                    QuizOption("o2", "Female camel", false),
                    QuizOption("o3", "Camel calf", false),
                    QuizOption("o4", "Horse", false)
                ),
                explanation = "'Lok' is an adult male camel."
            )
        )
    ),

    // Unit 10: Sheep, Rams & Lambs
    LessonUnit(
        id = "unit_10_sheep_rams",
        unitNumber = 10,
        title = "Sheep, Rams & Lambs",
        titleArabic = "میلہہ، خرّ، سور و کُرّ",
        subtitle = "Pastoral livestock: ewe, ram, lamb, and flock",
        iconName = "grass",
        summary = "Pastoral nomadism revolves around sheep. Learn the terms for sheep, ram, lamb, and a whole flock.",
        phrases = listOf(
            LessonPhrase("p10_1", "Melh", "میلہہ", "Sheep", "General term for sheep.", "Maylh"),
            LessonPhrase("p10_2", "Kharr", "خرّ", "Ram (male sheep)", "Adult male ram.", "Khahrr"),
            LessonPhrase("p10_3", "Sor", "سور", "Lamb", "Young lamb.", "Sohr"),
            LessonPhrase("p10_4", "Kurr", "کُرّ", "Flock of sheep", "An entire flock of sheep.", "Koorr")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q10_1",
                question = "What is a 'Flock of sheep' called in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Kurr", true),
                    QuizOption("o2", "Melh", false),
                    QuizOption("o3", "Buzgal", false),
                    QuizOption("o4", "Kharr", false)
                ),
                explanation = "'Kurr' (کُرّ) denotes a flock of sheep."
            ),
            QuizQuestion(
                id = "q10_2",
                question = "What is 'Kharr' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Ram (male sheep)", true),
                    QuizOption("o2", "Lamb", false),
                    QuizOption("o3", "Horse", false),
                    QuizOption("o4", "Tiger", false)
                ),
                explanation = "'Kharr' is an adult ram."
            )
        )
    ),

    // Unit 11: Goats & Donkeys
    LessonUnit(
        id = "unit_11_goats_donkeys",
        unitNumber = 11,
        title = "Goats, Herds & Donkeys",
        titleArabic = "ہیٹ، بزگل و بیش",
        subtitle = "Goat herds and pack animals",
        iconName = "agriculture",
        summary = "Learn the terms for goats, goat herds, and working donkeys.",
        phrases = listOf(
            LessonPhrase("p11_1", "Hett", "ہیٹ", "Goat", "A goat.", "Haytt"),
            LessonPhrase("p11_2", "Buzgal", "بزگل", "Herd of goats", "A collective herd of goats.", "Booz-guhl"),
            LessonPhrase("p11_3", "Besh", "بیش", "Donkey", "Working pack donkey.", "Baysh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q11_1",
                question = "What is the Brahui word for a 'Herd of goats'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Buzgal", true),
                    QuizOption("o2", "Kurr", false),
                    QuizOption("o3", "Hett", false),
                    QuizOption("o4", "Besh", false)
                ),
                explanation = "'Buzgal' means a herd of goats."
            ),
            QuizQuestion(
                id = "q11_2",
                question = "What does 'Hett' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Goat", true),
                    QuizOption("o2", "Sheep", false),
                    QuizOption("o3", "Donkey", false),
                    QuizOption("o4", "Bird", false)
                ),
                explanation = "'Hett' is a goat."
            )
        )
    ),

    // Unit 12: Wild Animals & Birds
    LessonUnit(
        id = "unit_12_wild_animals_birds",
        unitNumber = 12,
        title = "Wild Animals & Birds",
        titleArabic = "شیر، چُک، گنجشک و کلاغ",
        subtitle = "Tigers, sparrows, doves, and crows",
        iconName = "flutter_dash",
        summary = "Explore Brahui names for birds and mountain wildlife.",
        phrases = listOf(
            LessonPhrase("p12_1", "Sher", "شیر", "Tiger / Big cat", "Tiger or lion.", "Shayr"),
            LessonPhrase("p12_2", "Chuck", "چُک", "Bird (general)", "Generic bird.", "Chook"),
            LessonPhrase("p12_3", "Ginjshik", "گنجشک", "Sparrow", "Little sparrow.", "Geenj-sheek"),
            LessonPhrase("p12_4", "Gogu / Kapot", "گوگو / کپوت", "Dove / Pigeon", "Dove or wild pigeon.", "Goh-goo / Kuh-poht"),
            LessonPhrase("p12_5", "Kalagh / Kaghi", "کلاغ / کاغی", "Crow / Raven", "Crow.", "Kuh-laagh / Kaah-ghee")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q12_1",
                question = "What is the generic Brahui word for 'Bird'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Chuck", true),
                    QuizOption("o2", "Ginjshik", false),
                    QuizOption("o3", "Kapot", false),
                    QuizOption("o4", "Sher", false)
                ),
                explanation = "'Chuck' (چُک) is bird."
            ),
            QuizQuestion(
                id = "q12_2",
                question = "What is 'Ginjshik'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Sparrow", true),
                    QuizOption("o2", "Crow", false),
                    QuizOption("o3", "Dove", false),
                    QuizOption("o4", "Tiger", false)
                ),
                explanation = "'Ginjshik' is a sparrow."
            )
        )
    ),

    // Unit 13: Head & Skull Anatomy
    LessonUnit(
        id = "unit_13_head_skull",
        unitNumber = 13,
        title = "Head, Skull & Forehead",
        titleArabic = "مُرو، کوپڑی و پیشانی",
        subtitle = "Anatomy: head, skull, and forehead",
        iconName = "face",
        summary = "Begin studying human body anatomy starting from the top of the head.",
        phrases = listOf(
            LessonPhrase("p13_1", "Murú / Kátum", "مُرو / کاتم", "Head", "The human head.", "Moo-roo"),
            LessonPhrase("p13_2", "Kopri", "کوپڑی", "Skull / Cranium", "Cranial skull.", "Kohp-ree"),
            LessonPhrase("p13_3", "Péshāni", "پیشانی", "Forehead", "Forehead (Persian loan in Brahui).", "Pay-shaah-nee")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q13_1",
                question = "What is the Brahui word for 'Head' in the grammar text?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Murú", true),
                    QuizOption("o2", "Mon", false),
                    QuizOption("o3", "Bá", false),
                    QuizOption("o4", "Dída", false)
                ),
                explanation = "'Murú' is head."
            ),
            QuizQuestion(
                id = "q13_2",
                question = "What does 'Kopri' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Skull", true),
                    QuizOption("o2", "Eye", false),
                    QuizOption("o3", "Nose", false),
                    QuizOption("o4", "Tooth", false)
                ),
                explanation = "'Kopri' means skull."
            )
        )
    )
)
