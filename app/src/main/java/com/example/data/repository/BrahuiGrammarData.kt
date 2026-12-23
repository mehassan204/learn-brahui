package com.example.data.repository

import com.example.data.model.*

/**
 * Comprehensive Brahui Grammar Rules and Linguistic Analysis
 * Derived from the classical canon including Denys Bray's "The Brahui Language"
 * and historical Dravidian-Brahui grammatical treatises.
 */
object BrahuiGrammarData {

    val allGrammarTopics: List<GrammarTopic> = listOf(
        // Topic 1: Dravidian Heritage & Linguistic Origins
        GrammarTopic(
            id = "gt_dravidian_heritage",
            title = "The Dravidian Enigma",
            titleArabic = "براہوئی نا دراوڑی بنداو",
            subtitle = "How an ancient Dravidian tongue survives in the highlands of Balochistan",
            category = "Foundations",
            overview = "Brahui is the sole Northern Dravidian language spoken west of the Indus River, separated by more than a thousand miles from its Dravidian sister tongues in Central and South India (such as Kurukh, Malto, Gondi, Tamil, Telugu, and Kannada). Despite being completely enveloped by Indo-Iranian languages (Balochi, Pashto, Persian, Sindhi, and Urdu) for millennia, Brahui tenaciously preserves its original Dravidian core: personal pronouns, grammatical case architecture, verbal conjugations, numerals from 1 to 3, and fundamental vocabulary.",
            dravidianHeritageNote = "Cognate comparison across classical Dravidian:\n• 'Water': Brahui 'Dír' ⟷ Tamil 'Nīr' / Telugu 'Nīru' / Malayalam 'Nīr'\n• 'Eye': Brahui 'Xán' ⟷ Tamil 'Kaṇ' / Kannada 'Kaṇṇu' / Telugu 'Kanna'\n• 'One': Brahui 'Asiṭ' ⟷ Tamil 'Ondru' / Telugu 'Okati' / Proto-Dravidian *or-\n• 'Hear': Brahui 'Bin' ⟷ Tamil 'Vin' / Kannada 'Binnu'\n• 'Fish': Brahui 'Mín' ⟷ Tamil 'Mīn' / Malayalam 'Mīn'",
            rules = listOf(
                GrammarRule(
                    title = "Morphological Retention & The Core Substratum",
                    description = "While Brahui has generously borrowed vocabulary for cultural, administrative, and technological items from Balochi, Persian, and Urdu, its morphological skeleton—how words are formed, conjugated, and linked in syntax—remains purely Dravidian.",
                    examples = listOf(
                        GrammarExample("Í dír tasha-wa", "ای دیر تشوا", "I will drink water", "Í (I, Dravidian root) + Dír (water, Dravidian root *nīr) + Tasha-wa (drink, future tense)."),
                        GrammarExample("Xán-ka dard kék", "خانکہ درد کیک", "My eye hurts", "Xán (eye, Proto-Dravidian *kaṇ) + enclitic pronoun '-ka' (my) + verb."),
                        GrammarExample("Asiṭ dásá bare-e", "اسِٹ داسا برِئے", "Let one come now", "Asiṭ (one, Dravidian cardinal) + dásá (now) + bare-e (subjunctive).")
                    )
                ),
                GrammarRule(
                    title = "Signature Phonemes: Voiceless Lateral Ł and Retroflex Ļ",
                    description = "Brahui preserves the voiceless alveolar lateral fricative /ɬ/ (written 'Ł' / 'ڂ'), identical to the Welsh 'll', and the retroflex lateral /ɭ/ (written 'Ļ' / 'ݪ'). These sounds are distinct hallmarks of Brahui phonology.",
                    examples = listOf(
                        GrammarExample("Beł mash-ṭí duzz-ik", "بیڂ مشٹی دزِک", "The gazelle runs in the mountain", "Beł (gazelle) contains the unique Brahui voiceless lateral /ɬ/."),
                        GrammarExample("Páł tash-is", "پاڂ تشیس", "Drink the milk", "Páł (milk) is cognate with Proto-Dravidian *pāl.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq1_1",
                    question = "To which primary language family does Brahui belong?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Dravidian (Northern Branch)", true),
                        QuizOption("o2", "Indo-Aryan", false),
                        QuizOption("o3", "Iranian", false),
                        QuizOption("o4", "Semitic", false)
                    ),
                    explanation = "Brahui is universally classified by historical linguists as a Northern Dravidian language."
                ),
                QuizQuestion(
                    id = "gq1_2",
                    question = "Which Brahui word for 'water' is cognate with Tamil 'Nīr'?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Dír", true),
                        QuizOption("o2", "Áp", false),
                        QuizOption("o3", "Páł", false),
                        QuizOption("o4", "Daghár", false)
                    ),
                    explanation = "Brahui 'Dír' (water) reflects the Proto-Dravidian root *nīr with an alveolar dental shift."
                )
            )
        ),

        // Topic 2: The Indefinite Article '-as' & Definiteness
        GrammarTopic(
            id = "gt_indefinite_article",
            title = "The Indefinite Article '-as'",
            titleArabic = "حرفِ تنکیر '-اس' و معین جوڑشت",
            subtitle = "How Brahui expresses 'a / an' and determines definiteness",
            category = "Foundations",
            overview = "Unlike English, which places an independent word ('a' or 'an') before nouns, Brahui suffixes '-as' directly to the end of any noun to indicate indefiniteness. Furthermore, Brahui possesses no dedicated definite article ('the'); definiteness is instead implied by the bare noun or by demonstrative pronouns ('dá', 'ó') and the definite adjective suffix ('-a').",
            dravidianHeritageNote = "The suffix '-as' is an enclitic contraction of the Dravidian numeral 'asiṭ' (one). Just as English 'an' derives from Germanic 'one', Brahui grammaticalized its own Dravidian word for 'one' into an indefinite suffix.",
            rules = listOf(
                GrammarRule(
                    title = "Basic Indefinite Formation",
                    description = "Attach '-as' directly to a singular noun ending in a consonant or vowel:\n• Bandagh (man) ➔ Bandagh-as (a man)\n• Kitáb (book) ➔ Kitáb-as (a book)\n• Urá (house) ➔ Urá-s (a house)\n• Púsh (flower) ➔ Púsh-as (a flower)",
                    examples = listOf(
                        GrammarExample("Bandaghas bass", "بندغس بس", "A man arrived", "Bandagh (man) + -as (a) = a man."),
                        GrammarExample("Í kitábas xuána-wa", "ای کتابس خوانوا", "I am reading a book", "Kitáb (book) + -as (a) = a book (indefinite object)."),
                        GrammarExample("Urás mash-ṭí bass", "اُراس مشٹی بس", "A house appeared on the mountain", "Urá (house) + -s (a house).")
                    )
                ),
                GrammarRule(
                    title = "The Oblique Indefinite Stem '-ase-'",
                    description = "When an indefinite noun takes any case ending (accusative, genitive, ablative, etc.), the suffix '-as' modifies to the oblique base '-ase-':\n• Bandagas-e = To a man / a man (Accusative)\n• Bandagas-na = Of a man (Genitive)\n• Bandagas-án = From a man (Ablative)\n• Bandagas-ṭí = In a man (Locative)",
                    examples = listOf(
                        GrammarExample("Í dád bandagas-e tissu-ṭ", "ای داد بندگسے تسُٹ", "I gave this to a man", "Bandagas-e: oblique indefinite base '-ase-' with accusative/dative '-e'."),
                        GrammarExample("Kitábase-na táxcha", "کتابسے نا طاقچہ", "The shelf of a book", "Kitábase-na: indefinite noun with genitive '-na'.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq2_1",
                    question = "How do you say 'a book' in Brahui using the indefinite article?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Kitábas", true),
                        QuizOption("o2", "Kitáb", false),
                        QuizOption("o3", "Dá kitáb", false),
                        QuizOption("o4", "Kitáb-e", false)
                    ),
                    explanation = "Adding '-as' to 'Kitáb' produces 'Kitábas' (a book)."
                ),
                QuizQuestion(
                    id = "gq2_2",
                    question = "What oblique stem is used when adding case suffixes to an indefinite noun?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-ase-", true),
                        QuizOption("o2", "-ák-", false),
                        QuizOption("o3", "-te-", false),
                        QuizOption("o4", "-ish-", false)
                    ),
                    explanation = "The indefinite '-as' transforms into the oblique base '-ase-' before case endings (e.g. Bandagas-án = from a man)."
                )
            )
        ),

        // Topic 3: The 8 Noun Cases & Declension Paradigm
        GrammarTopic(
            id = "gt_noun_cases",
            title = "The 8 Noun Cases",
            titleArabic = "اسم نا حالت و اعراب آک",
            subtitle = "The complete Brahui nominal declension system",
            category = "Nouns & Cases",
            overview = "Brahui expresses syntactic relationships through a rich, agglutinative system of 8 nominal cases. Instead of separate prepositions, case suffixes are attached directly to the noun stem. The stem remains remarkably stable throughout the declension.",
            dravidianHeritageNote = "Agglutinative case stacking is the quintessential Dravidian morphological trait. Compare the Brahui Locative '-ṭí' and Genitive '-na' with classical South Dravidian postpositional locatives and genitives.",
            rules = listOf(
                GrammarRule(
                    title = "The 8 Case Endings Paradigm",
                    description = "1. Nominative: (stem) — Subject\n2. Accusative/Dative: '-e' — Direct/Indirect Object ('to')\n3. Genitive: '-na' — Possession ('of')\n4. Instrumental: '-aṭ' — Means / Agency ('by means of', 'with')\n5. Ablative: '-án' — Source / Separation ('from')\n6. Locative: '-ṭí' / '-aṭí' — Location ('in', 'inside', 'at')\n7. Associative: '-to' — Company ('together with')\n8. Vocative: '-á' — Direct address ('O...!')",
                    examples = listOf(
                        GrammarExample("Urá-ṭí sharr e", "اُراٹی شّر ہے", "It is good inside the house", "Urá (house) + Locative '-ṭí' (in)."),
                        GrammarExample("Shahr-án pēsh-tammá", "شہر آن پیش تمّا", "He came out from the city", "Shahr (city) + Ablative '-án' (from)."),
                        GrammarExample("Ílum-to hiná", "ایلم تو ہِنا", "He went with his brother", "Ílum (brother) + Associative '-to' (with)."),
                        GrammarExample("Qalam-aṭ nwishtá kare", "قلم اٹ نبشتہ کرے", "He wrote with a pen", "Qalam (pen) + Instrumental '-aṭ' (by means of).")
                    )
                ),
                GrammarRule(
                    title = "Case Suffix Stacking on Vowel vs Consonant Stems",
                    description = "When noun stems end in a vowel, vowels generally do not drop. E.g., 'Mash' (consonant) ➔ 'Mash-aṭí', while 'Urá' (vowel) ➔ 'Urá-ṭí'. The vocative is marked by an elongated '-á': 'Már-á!' (O son!).",
                    examples = listOf(
                        GrammarExample("Báwa-na urá", "باوہ نا اُرا", "Father's house", "Báwa (father) + Genitive '-na'."),
                        GrammarExample("Ey xudá-yá!", "اے خدایا!", "O God!", "Vocative invocation '-yá'.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq3_1",
                    question = "Which suffix denotes the Instrumental case ('by means of' / 'with a tool')?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-aṭ", true),
                        QuizOption("o2", "-án", false),
                        QuizOption("o3", "-to", false),
                        QuizOption("o4", "-na", false)
                    ),
                    explanation = "'-aṭ' is the Instrumental suffix: e.g. 'Tufak-aṭ' = with a gun / by rifle."
                ),
                QuizQuestion(
                    id = "gq3_2",
                    question = "What does 'Ílum-to' mean?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "With the brother (Associative)", true),
                        QuizOption("o2", "From the brother", false),
                        QuizOption("o3", "To the brother", false),
                        QuizOption("o4", "Brother's", false)
                    ),
                    explanation = "'-to' marks the Associative / Sociative case meaning 'together with'."
                )
            )
        ),

        // Topic 4: Noun Plurals: Regular, Collective & Oblique Bases
        GrammarTopic(
            id = "gt_noun_plurals",
            title = "Plural Formations & Oblique Plural Bases",
            titleArabic = "اسم نا جمع و جمع نا اعراب آک",
            subtitle = "Mastering -k, -ák, -t and the oblique case connector -te-",
            category = "Nouns & Cases",
            overview = "Brahui forms plurals using three distinct morphological mechanisms based on the phonetic termination of the singular noun. Crucially, when plural nouns are inflected with case suffixes, they attach to a special oblique plural base ending in '-te-'.",
            dravidianHeritageNote = "The plural suffixes '-k' and '-ák' directly reflect the Proto-Dravidian plural marker *-ka! / *-ga!. In Tamil and Kannada, plurals also end in '-gaḷ' / '-kaḷ'.",
            rules = listOf(
                GrammarRule(
                    title = "The 3 Plural Categories in the Nominative",
                    description = "1. Consonant stems add '-ák':\n• Shahr (city) ➔ Shahr-ák (cities)\n• Mash (mountain) ➔ Mash-ák (mountains)\n• Kitáb (book) ➔ Kitáb-ák (books)\n\n2. Vowel stems add '-k':\n• Urá (house) ➔ Urá-k (houses)\n• Bandí (prisoner) ➔ Bandí-k (prisoners)\n\n3. Organic & Kinship plurals in '-t':\n• Már (son) ➔ Már-t (sons)\n• Masiṛ (daughter) ➔ Masiṛ-t (daughters)\n• Xalk (village) ➔ Xalk-t (villages)",
                    examples = listOf(
                        GrammarExample("Mash-ák báz barz o", "مشاک باز برز او", "The mountains are very high", "Mash (mountain) + -ák (plural marker)."),
                        GrammarExample("Urá-k safá o", "اُراک صفا او", "The houses are clean", "Urá (house) + -k (plural marker for vowel stems)."),
                        GrammarExample("Már-t bass-ur", "مارت بسُر", "The sons came", "Már (son) + -t (kinship plural).")
                    )
                ),
                GrammarRule(
                    title = "The Oblique Plural Connector '-te-'",
                    description = "In the plural, case suffixes are NEVER attached directly to '-ák' or '-k'. Instead, the noun adopts the oblique plural base '-te-':\n• Shahr-te-án = From the cities (NOT Shahrák-án)\n• Urá-te-ṭí = In the houses (NOT Urák-ṭí)\n• Már-te-na = Of the sons (NOT Márt-na)\n• Kitáb-te-e = To the books (NOT Kitábák-e)",
                    examples = listOf(
                        GrammarExample("Már-te-e pán", "مارتے پان", "Tell the sons", "Már-te-e: plural noun 'már' + oblique plural '-te-' + dative '-e'."),
                        GrammarExample("Shahr-te-án dír huting-ik", "شہرتیان دیر ہتِنگِک", "Water is brought from the cities", "Shahr-te-án: city + oblique plural '-te-' + ablative '-án'.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq4_1",
                    question = "How do you form the plural of 'Urá' (house, ending in vowel)?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Urák", true),
                        QuizOption("o2", "Urá-ák", false),
                        QuizOption("o3", "Urá-t", false),
                        QuizOption("o4", "Urá-te", false)
                    ),
                    explanation = "Nouns ending in a vowel take '-k' in the nominative plural: Urá ➔ Urák."
                ),
                QuizQuestion(
                    id = "gq4_2",
                    question = "What is the correct form for 'In the houses' using the oblique plural?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Urá-te-ṭí", true),
                        QuizOption("o2", "Urák-ṭí", false),
                        QuizOption("o3", "Urá-ṭí-k", false),
                        QuizOption("o4", "Urá-án", false)
                    ),
                    explanation = "Plural nouns use the oblique base '-te-' before case endings: Urá + te + ṭí = Urá-te-ṭí."
                )
            )
        ),

        // Topic 5: Gender Absence & Natural Gender Distinctions
        GrammarTopic(
            id = "gt_gender_system",
            title = "Absence of Grammatical Gender",
            titleArabic = "جنس و تذکیر و تانیث نا نظام",
            subtitle = "Why Brahui simplified gender and how biological sex is marked",
            category = "Nouns & Cases",
            overview = "Unlike Southern Dravidian languages (which distinguish masculine, feminine, and neuter) and Indo-Aryan languages (which assign masculine or feminine to every inanimate object), Brahui has entirely abandoned grammatical gender. There is no grammatical masculine or feminine distinction in nouns, adjectives, or verbs. When natural sex must be specified, Brahui uses lexical terms or prefixes.",
            dravidianHeritageNote = "While Central and Southern Dravidian maintained gender systems based on rational vs non-rational beings, Brahui underwent profound contact simplification, shedding grammatical gender completely.",
            rules = listOf(
                GrammarRule(
                    title = "Gender Neutrality Across Parts of Speech",
                    description = "In Brahui:\n• The 3rd person pronoun 'Ó' serves equally for 'he', 'she', and 'it'.\n• Verbs take identical endings regardless of the subject's gender: 'Ó bass' = He came / She came / It arrived.\n• Adjectives do not change form for gender.",
                    examples = listOf(
                        GrammarExample("Ó dásá bass", "او داسا بس", "He arrived / She arrived", "'Ó' is completely gender-neutral for 3rd person singular."),
                        GrammarExample("Dá chukk sharr e", "دا چُک شّر ہے", "This child / bird is pretty", "Adjective 'sharr' remains invariant.")
                    )
                ),
                GrammarRule(
                    title = "Marking Natural Gender with 'Nar' (Male) and 'Mádina' (Female)",
                    description = "For animals and birds, natural gender is specified by prefixing 'Nar' (male) or 'Mádina' (female):\n• Nar-hík = Male camel | Mádina-hík = Female camel\n• Nar-xarás = Bull | Mádina-xarás / Gú = Cow\n• Nar-xar = Ram | Mádina-meṣh = Ewe\nFor human beings, distinct lexical terms are used: Báwa (father) / Lummá (mother); Már (son) / Masiṛ (daughter).",
                    examples = listOf(
                        GrammarExample("Nar-hík báz zór-ak e", "نرہیک باز زوراک ہے", "The male camel is very strong", "Nar-hík specifies a male camel."),
                        GrammarExample("Mádina-hík páł étik", "مادینہ ہیک پاڂ ایتِک", "The female camel gives milk", "Mádina-hík designates a female camel.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq5_1",
                    question = "How does Brahui express 'She arrived' versus 'He arrived' in verbs?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "With the identical verb form 'Ó bass' (No gender distinction)", true),
                        QuizOption("o2", "By adding a feminine suffix -í", false),
                        QuizOption("o3", "By altering the vowel of the verb root", false),
                        QuizOption("o4", "By using a special feminine pronoun only", false)
                    ),
                    explanation = "Brahui has completely dropped grammatical gender in verbs and pronouns; 'Ó bass' means both 'He arrived' and 'She arrived'."
                ),
                QuizQuestion(
                    id = "gq5_2",
                    question = "Which prefix designates a female animal in Brahui?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Mádina-", true),
                        QuizOption("o2", "Nar-", false),
                        QuizOption("o3", "Beł-", false),
                        QuizOption("o4", "Chunakk-", false)
                    ),
                    explanation = "'Mádina-' is prefixed to denote female animals (e.g. Mádina-hík = female camel)."
                )
            )
        ),

        // Topic 6: Adjectives & Attributive Inflexion (-o, -a, -k)
        GrammarTopic(
            id = "gt_adjectives_attributive",
            title = "Adjectives & Attributive Inflexion",
            titleArabic = "صفت نا اعراب آک (-و، -ا، -ک)",
            subtitle = "The mandatory suffixes -o and -a when qualifying nouns",
            category = "Adjectives & Adverbs",
            overview = "One of the most characteristic rules in Denys Bray's grammar is that an adjective in Brahui cannot simply stand before a noun in its bare root form. When used attributively (before a noun), an adjective MUST take a special attributive formative suffix depending on whether the following noun is indefinite, definite, or plural!",
            dravidianHeritageNote = "Attributive adjectival suffixes are a distinctive Dravidian structure (compare Tamil relative participles and adjectival formatives in -a / -iya).",
            rules = listOf(
                GrammarRule(
                    title = "Rule 1: Indefinite Attributive Suffix '-o'",
                    description = "When qualifying an INDEFINITE noun (a noun with the article '-as'), the adjective must take the suffix '-o':\n• Sharr (good) + Bandaghas (a man) ➔ Sharr-o bandaghas (a good man)\n• Chunakk (little) + Máras (a boy) ➔ Chunakk-o máras (a little boy)\n• Báz (much/many) + Daggáras (a land) ➔ Báz-o daggáras (a large land)",
                    examples = listOf(
                        GrammarExample("Dád sharr-o kitábas e", "داد شّرو کتابس ہے", "This is a good book", "Sharr-o: adjective 'sharr' inflected with indefinite attributive '-o' before 'kitábas'."),
                        GrammarExample("Chunakk-o máras bass", "چنکو مارس بس", "A little boy arrived", "Chunakk-o: adjective 'chunakk' taking '-o' before indefinite 'máras'.")
                    )
                ),
                GrammarRule(
                    title = "Rule 2: Definite Attributive Suffix '-a' or '-e'",
                    description = "When qualifying a DEFINITE noun (a specific person or thing without '-as'), the adjective must take the suffix '-a' (or '-e'):\n• Sharr-a bandagh = The good man\n• Chunakk-a már = The little boy\n• Púshkun-a urá = The new house",
                    examples = listOf(
                        GrammarExample("Sharr-a bandagh dád e", "شّرا بندغ داد ہے", "The good man is this one", "Sharr-a: adjective taking definite attributive '-a' before bare noun 'bandagh'."),
                        GrammarExample("Púshkun-a urá mash-ṭí e", "پُشکنا اُرا مشٹی ہے", "The new house is on the mountain", "Púshkun-a: definite form of 'púshkun' (new).")
                    )
                ),
                GrammarRule(
                    title = "Rule 3: Predicative Adjectives Take NO Suffixes",
                    description = "When the adjective is used predicatively (following the noun and linked by 'is/are'), it remains in its bare root form with NO suffix:\n• Dá bandagh sharr e = This man is good.\n• Mash-ák barz o = The mountains are high.",
                    examples = listOf(
                        GrammarExample("Dá kitáb báz sharr e", "دا کتاب باز شّر ہے", "This book is very good", "Sharr appears as a bare root in predicative position.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq6_1",
                    question = "Which suffix must be added to 'Sharr' (good) before 'Bandaghas' (a man)?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-o (Sharr-o bandaghas)", true),
                        QuizOption("o2", "-a (Sharr-a bandaghas)", false),
                        QuizOption("o3", "-ák (Sharr-ák bandaghas)", false),
                        QuizOption("o4", "No suffix is needed", false)
                    ),
                    explanation = "Before indefinite nouns (ending in -as), adjectives take the attributive formative '-o'."
                ),
                QuizQuestion(
                    id = "gq6_2",
                    question = "How do you translate 'The good man' (definite)?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Sharr-a bandagh", true),
                        QuizOption("o2", "Sharr-o bandagh", false),
                        QuizOption("o3", "Sharr bandaghas", false),
                        QuizOption("o4", "Bandagh sharr e", false)
                    ),
                    explanation = "Definite nouns take the attributive adjectival suffix '-a': Sharr-a bandagh (The good man)."
                )
            )
        ),

        // Topic 7: Comparison of Adjectives (Comparative & Superlative)
        GrammarTopic(
            id = "gt_adjectives_comparison",
            title = "Degrees of Comparison",
            titleArabic = "صفت نا درجات (تفضیلِ بعض و کل)",
            subtitle = "Comparative suffixes (-tir / -kar) and the ablative standard (-án)",
            category = "Adjectives & Adverbs",
            overview = "Brahui expresses comparison primarily through syntactic comparison using the standard in the Ablative case ('-án'), alongside morphological comparative suffixes borrowed from or influenced by neighbouring linguistic areas ('-tir' / '-kar'). The superlative is constructed by stating 'better than all' using 'kulleán'.",
            dravidianHeritageNote = "Using the ablative case ('from / than') as the pivot for comparison is an authentic Dravidian syntactic pattern (e.g. Tamil 'avaṉ-ai-viḍa' / ablative comparison).",
            rules = listOf(
                GrammarRule(
                    title = "Syntactic Comparison with the Ablative Case '-án'",
                    description = "The most natural and common way to compare two entities is to put the noun being compared against into the Ablative case ('-án'), followed by the simple adjective:\n• Formula: [Subject] + [Object of Comparison + '-án'] + [Adjective] + [e]\n• Dá dár-án sharr e = This is better than that (lit. 'This from-that is good').",
                    examples = listOf(
                        GrammarExample("Dá kitáb ó kitáb-án sharr e", "دا کتاب او کتاب آن شّر ہے", "This book is better than that book", "Ó kitáb-án: standard of comparison in the ablative case '-án'."),
                        GrammarExample("Már lummá-án barz e", "مار لمّا آن برز ہے", "The son is taller than the mother", "Lummá-án: 'than mother' using the ablative suffix.")
                    )
                ),
                GrammarRule(
                    title = "Morphological Comparative Suffixes '-tir' & '-kar'",
                    description = "Adjectives can also take the comparative formative suffix '-tir' or '-kar':\n• Sharr (good) ➔ Sharr-tir (better)\n• Zór-ák (strong) ➔ Zór-ák-tir (stronger)\n• Chunakk (small) ➔ Chunakk-tir (smaller)",
                    examples = listOf(
                        GrammarExample("Dád sharr-tir-o kárēmas e", "داد شّرتِرو کاریمس ہے", "This is a better piece of work", "Sharr-tir: comparative adjective with attributive '-o'."),
                        GrammarExample("Ó karr-kar e", "او کرکر ہے", "He is somewhat deaf", "-kar indicating a degree or approximation.")
                    )
                ),
                GrammarRule(
                    title = "The Superlative: 'Kulle-án' (Than All)",
                    description = "To express the superlative degree ('the best', 'the highest'), Brahui places 'kulle-án' (from all / than everyone) before the adjective:\n• Kulle-án sharr = The best (lit. good from all)\n• Kulle-án barz-a mash = The highest mountain",
                    examples = listOf(
                        GrammarExample("Dá mash kulle-án barz e", "دا مش کلّے آن برز ہے", "This mountain is the highest of all", "Kulle-án (from all) expresses the superlative degree."),
                        GrammarExample("Ó kulle-án dáná e", "او کلّے آن دانا ہے", "He is the wisest of all", "Kulle-án + adjective.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq7_1",
                    question = "Which noun case ending is required for the object of comparison ('better than X')?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Ablative (-án)", true),
                        QuizOption("o2", "Locative (-ṭí)", false),
                        QuizOption("o3", "Genitive (-na)", false),
                        QuizOption("o4", "Instrumental (-aṭ)", false)
                    ),
                    explanation = "The Ablative case suffix '-án' ('from') establishes the comparison baseline (e.g. Ó kitáb-án = than that book)."
                ),
                QuizQuestion(
                    id = "gq7_2",
                    question = "How do you say 'the highest of all' in Brahui?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Kulle-án barz", true),
                        QuizOption("o2", "Barz-tir", false),
                        QuizOption("o3", "Sharr-a barz", false),
                        QuizOption("o4", "Barz-o", false)
                    ),
                    explanation = "'Kulle-án barz' (literally 'high above all') forms the superlative."
                )
            )
        ),

        // Topic 8: Numerals: Cardinals, Ordinals & Dravidian Roots
        GrammarTopic(
            id = "gt_numerals_system",
            title = "Numerals: Cardinals, Ordinals & Collectives",
            titleArabic = "شمار و اعداد (اصلی، ترتیبی، اجتماعی)",
            subtitle = "The Dravidian roots of 1-3 and ordinal constructions",
            category = "Numerals & Measures",
            overview = "Brahui preserves authentic Dravidian roots for the first three cardinal numbers: Asiṭ (1), Irat (2), and Mushiṭ (3). The higher cardinal numbers were replaced over historical centuries by Indo-Iranian loans (Chár, Panch, Shash, etc.). The language features a regular system for generating ordinal numbers ('first', 'second', 'third') and collective numbers ('both', 'all three').",
            dravidianHeritageNote = "• Asiṭ (One): Dravidian *or- / *on- (Tamil 'Ondru', Telugu 'Ondu')\n• Irat (Two): Dravidian *ir- (Tamil 'Iraṇḍu', Telugu 'Reṇḍu')\n• Mushiṭ (Three): Dravidian *mū- (Tamil 'Mūṉṟu', Telugu 'Mūḍu')",
            rules = listOf(
                GrammarRule(
                    title = "Cardinal Numbers & Attributive Forms",
                    description = "When cardinal numbers stand alone as nouns, they end in '-iṭ' / '-at':\n• 1: Asiṭ | 2: Irat | 3: Mushiṭ\n• 4: Chár | 5: Panch | 6: Shash | 7: Haft | 8: Hasht | 9: Nóh | 10: Dah\n\nWhen placed before nouns, 1-3 often shorten to combining stems:\n• As (one / a) ➔ As bandagh (one person)\n• Irá (two) ➔ Irá bandagh (two people)\n• Musí (three) ➔ Musí de (three days)",
                    examples = listOf(
                        GrammarExample("Irá márt bass-ur", "ارا مارت بسُر", "Two sons arrived", "Irá: combining stem of 'irat' before a noun."),
                        GrammarExample("Musí de-án gud", "مسی دے آن گد", "After three days", "Musí: combining stem of 'mushiṭ' (3) before 'de' (day)."),
                        GrammarExample("Kane asiṭ ét", "کنے اسِٹ ایت", "Give me one", "Asiṭ stands alone as a noun object.")
                    )
                ),
                GrammarRule(
                    title = "Ordinal Numbers with '-míko'",
                    description = "Ordinal numbers indicate order in a series. They are derived by adding '-míko' (or '-amíko'):\n• 1st: Awwalo / Awwalmíko (or Muhí)\n• 2nd: Iraṭ-ṭamíko (second)\n• 3rd: Mushiṭ-ṭamíko (third)\n• 4th: Chár-amíko (fourth)\n• 5th: Panch-amíko (fifth)",
                    examples = listOf(
                        GrammarExample("Iraṭ-ṭamíko sabaq", "ارٹّمیکو سبق", "The second lesson", "Iraṭ (2) + -ṭamíko = second."),
                        GrammarExample("Mushiṭ-ṭamíko de", "مشٹّمیکو دے", "The third day", "Mushiṭ (3) + -ṭamíko = third.")
                    )
                ),
                GrammarRule(
                    title = "Collective Numerals with '-o'",
                    description = "Collective numbers denote a group acting together. Formed by adding '-o':\n• Iratt-o = Both together\n• Mushiṭṭ-o = All three together\n• Cháro = All four together",
                    examples = listOf(
                        GrammarExample("Iratt-o hiná-r", "ارٹّو ہِنار", "Both of them went together", "Iratt-o: collective form meaning 'both together'.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq8_1",
                    question = "Which cardinal numbers in Brahui are of Dravidian origin?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "1 (Asiṭ), 2 (Irat), and 3 (Mushiṭ)", true),
                        QuizOption("o2", "Only 10 (Dah)", false),
                        QuizOption("o3", "All numbers up to 100", false),
                        QuizOption("o4", "None, all are borrowed", false)
                    ),
                    explanation = "Only the first three numerals (Asiṭ, Irat, Mushiṭ) derive from Proto-Dravidian roots."
                ),
                QuizQuestion(
                    id = "gq8_2",
                    question = "What suffix creates ordinal numbers like 'second' and 'third'?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-míko / -ṭamíko", true),
                        QuizOption("o2", "-tir", false),
                        QuizOption("o3", "-ák", false),
                        QuizOption("o4", "-te", false)
                    ),
                    explanation = "'-míko' or '-ṭamíko' derives ordinals: Iraṭ-ṭamíko (2nd), Mushiṭ-ṭamíko (3rd)."
                )
            )
        ),

        // Topic 9: Personal & Demonstrative Pronouns
        GrammarTopic(
            id = "gt_pronouns_paradigm",
            title = "Personal & Demonstrative Pronouns",
            titleArabic = "شخصی و اشاری ضمیر آک",
            subtitle = "Independent pronouns and 3-way demonstrative deixis",
            category = "Pronouns & Enclitics",
            overview = "Brahui possesses full independent personal pronouns that decline through the 8 cases just like nouns, with suppletive stems in the oblique cases. Furthermore, its demonstrative pronoun system is tripartite (three-way), distinguishing between what is close to the speaker, what is near the listener, and what is remote.",
            dravidianHeritageNote = "The 1st person singular 'Í' (I) and 1st plural 'Nan' (We) are flawless cognates with Dravidian *yān / *nām (compare Tamil 'Nāṉ' [I] / 'Nām' [We], Kannada 'Nānu').",
            rules = listOf(
                GrammarRule(
                    title = "Personal Pronouns Paradigm",
                    description = "• 1st Sing: Í (I) | Oblique: Kane (Me), Kanna (My)\n• 2nd Sing: Ní (You) | Oblique: Ne (You), Na (Your)\n• 3rd Sing: Ó / Dád (He, She, It) | Oblique: Óde / Dāde (Him/Her), Óna / Dána (His/Her)\n• 1st Plur: Nan (We) | Oblique: Nane (Us), Nanna (Our)\n• 2nd Plur: Num (You all) | Oblique: Nume (You all), Numá (Your all's)\n• 3rd Plur: Ofk / Dáfk (They) | Oblique: Ofte (Them), Oftá (Their)",
                    examples = listOf(
                        GrammarExample("Í shahr-e hin-i-va", "ای شہرے ہِنِوا", "I will go to the city", "Í: 1st person singular nominative pronoun."),
                        GrammarExample("Kane kitáb-e ét", "کنے کتابے ایت", "Give me the book", "Kane: 1st person singular dative/accusative pronoun."),
                        GrammarExample("Nanna urá dád e", "ننا اُرا داد ہے", "Our house is this", "Nanna: 1st person plural genitive pronoun ('our').")
                    )
                ),
                GrammarRule(
                    title = "Three-Way Demonstrative Deixis",
                    description = "Brahui has three distinct degrees of demonstratives:\n1. Proximate ('dá' / 'dád'): Near the speaker ('this')\n2. Intermediate ('ó'): Near the person spoken to or previously mentioned ('that')\n3. Distant / Remote ('é' / 'éd'): Far from both speaker and listener ('that over there yonder')",
                    examples = listOf(
                        GrammarExample("Dá kitáb kanna e", "دا کتاب کنا ہے", "This book (here) is mine", "Dá: proximate demonstrative."),
                        GrammarExample("É mash báz barz e", "اے مش باز برز ہے", "That mountain yonder is very high", "É: remote demonstrative indicating distant entities.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq9_1",
                    question = "What is the oblique dative form of 'Í' (I), meaning 'to me / me'?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Kane", true),
                        QuizOption("o2", "Kanna", false),
                        QuizOption("o3", "Í-e", false),
                        QuizOption("o4", "Ne", false)
                    ),
                    explanation = "'Kane' is the irregular oblique accusative/dative form of 'Í' (I)."
                ),
                QuizQuestion(
                    id = "gq9_2",
                    question = "Which demonstrative pronoun denotes an object that is distant or 'over there'?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "É / Éd", true),
                        QuizOption("o2", "Dá / Dád", false),
                        QuizOption("o3", "Ó", false),
                        QuizOption("o4", "Asiṭ", false)
                    ),
                    explanation = "'É' / 'Éd' expresses remote demonstrative distance ('that yonder')."
                )
            )
        ),

        // Topic 10: Enclitic Pronominal Suffixes (-ka, -ne, -ta...)
        GrammarTopic(
            id = "gt_enclitic_pronouns",
            title = "Enclitic Pronominal Suffixes",
            titleArabic = "ضمیر متصل (نشانی آک)",
            subtitle = "Attached suffixes denoting possession (-ka, -ne, -ta) and verb objects",
            category = "Pronouns & Enclitics",
            overview = "One of the most expressive and fluid aspects of spoken Brahui is its system of enclitic pronominal suffixes. Instead of using separate possessive pronouns or object pronouns, Brahui can attach contracted markers directly to nouns, postpositions, and verbs.",
            dravidianHeritageNote = "While enclitic pronominals are also prominent in neighbouring Iranian languages (like Balochi and Persian), Brahui uses them with unique syntax, affixing them seamlessly to Dravidian verbal bases.",
            rules = listOf(
                GrammarRule(
                    title = "Possessive Enclitics Attached to Nouns",
                    description = "Attached directly to nouns to denote ownership:\n• 1st Sing: '-ka' = My (Báwa-ka = my father)\n• 2nd Sing: '-ne' = Your (Kitáb-ne = your book)\n• 3rd Sing: '-ta' = His / Her / Its (Urá-ta = his/her house)\n• 1st Plur: '-nan' = Our (Shahr-nan = our city)\n• 2nd Plur: '-num' = Your all's (Márt-num = your sons)\n• 3rd Plur: '-tá' = Their (Daghár-tá = their land)",
                    examples = listOf(
                        GrammarExample("Pin-ne ant e?", "پِن نے انت ہے؟", "What is your name?", "Pin (name) + -ne (your) + ant (what) + e (is)."),
                        GrammarExample("Lummá-ka bass", "لمّا کہ بس", "My mother arrived", "Lummá (mother) + -ka (my enclitic)."),
                        GrammarExample("Báwa-ta hiná", "باوہ تہ ہِنا", "His father departed", "Báwa (father) + -ta (his enclitic).")
                    )
                ),
                GrammarRule(
                    title = "Object Enclitics Attached to Verbs",
                    description = "When suffixed to a verb, these enclitics denote the pronominal direct or indirect object of the action:\n• Xalku-ta = He struck him (Xalk [he struck] + -ta [him])\n• Tissu-ka = He gave me (Tiss [he gave] + -ka [to me])\n• Páni-ne = Let me tell you (Páni + -ne)",
                    examples = listOf(
                        GrammarExample("Ó kitáb-e tissu-ka", "او کتابے تسُکہ", "He gave me the book", "Tissu-ka: verb 'tiss' (gave) + enclitic '-ka' (to me)."),
                        GrammarExample("Xalku-tá", "خَلکُ تا", "He struck them", "Xalk (struck) + -tá (them).")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq10_1",
                    question = "Which enclitic suffix indicates 'his / her' when attached to a noun?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-ta", true),
                        QuizOption("o2", "-ka", false),
                        QuizOption("o3", "-ne", false),
                        QuizOption("o4", "-nan", false)
                    ),
                    explanation = "'-ta' signifies 3rd person singular possessive enclitic ('his / her / its')."
                ),
                QuizQuestion(
                    id = "gq10_2",
                    question = "What does 'Tissu-ka' mean when the enclitic '-ka' is suffixed to the verb 'tiss' (gave)?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "He gave to me", true),
                        QuizOption("o2", "I gave to him", false),
                        QuizOption("o3", "He gave to you", false),
                        QuizOption("o4", "My gift", false)
                    ),
                    explanation = "Suffixed to a verb, '-ka' serves as the 1st person object pronoun ('to me')."
                )
            )
        ),

        // Topic 11: Reflexive & Interrogative Pronouns
        GrammarTopic(
            id = "gt_reflexive_interrogative",
            title = "Reflexive & Interrogative Pronouns",
            titleArabic = "تاکیدی و استفہامی ضمیر آک",
            subtitle = "The Dravidian reflexive 'Ten-' (self) and question words (Dēr, Ant...)",
            category = "Pronouns & Enclitics",
            overview = "Brahui uses the ancient Dravidian reflexive base 'Tēn-' (self / oneself) to express reflexive actions and emphatic identity. It also features a comprehensive array of interrogative pronouns to pose questions regarding identity, location, manner, and quantity.",
            dravidianHeritageNote = "Brahui 'Tēn' (self) is directly identical to Proto-Dravidian *tān / *tām (Tamil 'Tāṉ', Telugu 'Tanu', Malayalam 'Tān'). This is one of the most undeniable Dravidian grammatical markers in the language.",
            rules = listOf(
                GrammarRule(
                    title = "The Reflexive Pronoun 'Tēn' (Self)",
                    description = "Refers back to the subject of the clause across all persons (1st, 2nd, and 3rd):\n• Tēne = Oneself / Myself / Yourself / Himself (Accusative)\n• Tēnaṭ = By oneself / In person (Instrumental)\n• Tēna = One's own (Genitive)\n• Tēn-to = With oneself (Associative)",
                    examples = listOf(
                        GrammarExample("Í tēne xan-āṭ", "ای تینے خناٹ", "I saw myself", "Tēne: reflexive object referring back to 1st person subject 'Í'."),
                        GrammarExample("Ó tēnaṭ bass", "او تینٹ بس", "He arrived in person (by himself)", "Tēnaṭ: instrumental reflexive indicating independent action."),
                        GrammarExample("Tēna báwa-na urá-e hiná", "تینا باوہ نا اُراے ہِنا", "He went to his own father's house", "Tēna: reflexive possessive 'one's own'.")
                    )
                ),
                GrammarRule(
                    title = "Core Interrogative Pronouns",
                    description = "• Dēr? = Who?\n• Ant? = What?\n• Ará? = Which?\n• Aráṛē? = Where?\n• Ará-vaxt? = When?\n• Amar? = How?\n• Axas? = How much? / How many?\n• Antas-e? = Why? (For what?)",
                    examples = listOf(
                        GrammarExample("Dāre dēr bass?", "دارے دیر بس؟", "Who arrived here?", "Dēr: interrogative pronoun for persons ('who')."),
                        GrammarExample("Ní ant kánsa?", "نی انت کانسہ؟", "What are you doing?", "Ant: interrogative pronoun for inanimate objects ('what')."),
                        GrammarExample("Ará kitáb-e xuánisa?", "ارا کتابے خوانسہ؟", "Which book are you reading?", "Ará: interrogative pronoun for selection ('which').")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq11_1",
                    question = "Which Dravidian reflexive pronoun translates to 'self / oneself' in Brahui?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Tēn", true),
                        QuizOption("o2", "Xán", false),
                        QuizOption("o3", "Bandagh", false),
                        QuizOption("o4", "Ó", false)
                    ),
                    explanation = "'Tēn' is the Proto-Dravidian reflexive root *tān (cognate with Tamil 'Tāṉ')."
                ),
                QuizQuestion(
                    id = "gq11_2",
                    question = "How do you ask 'Who?' in Brahui?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Dēr?", true),
                        QuizOption("o2", "Ant?", false),
                        QuizOption("o3", "Ará?", false),
                        QuizOption("o4", "Axas?", false)
                    ),
                    explanation = "'Dēr?' is the interrogative pronoun for 'Who?'."
                )
            )
        ),

        // Topic 12: Verbal Roots, Infinitive & Conjugation Classes
        GrammarTopic(
            id = "gt_verb_classes",
            title = "Verbal Roots & Conjugation Classes",
            titleArabic = "فعل نا رِش و مصدر نا اقسام",
            subtitle = "The infinitive in -ing, base stems, and weak vs strong verbs",
            category = "Verbs & Conjugation",
            overview = "The Brahui verb is agglutinative, built around an unyielding verbal root upon which tense, mood, person, and voice markers are stacked. All infinitives terminate in '-ing' (e.g. Xuán-ing, Kun-ing, Xal-ing). Verbs are divided into classes according to the phonetic behavior of the stem and past-tense formation.",
            dravidianHeritageNote = "The infinitive termination '-ing' and the agglutinative affixation of person markers are classic Dravidian morphology.",
            rules = listOf(
                GrammarRule(
                    title = "The Infinitive and the Imperative Stem",
                    description = "Drop the infinitive suffix '-ing' to uncover the raw verbal root:\n• Xuán-ing (to read) ➔ Root: 'Xuán-'\n• Bin-ing (to hear) ➔ Root: 'Bin-'\n• Tif-ing (to give) ➔ Root: 'Tif-'\n\nThe Imperative is formed by adding '-ak' (Singular) and '-bo' (Plural):\n• Bin-ak! = Listen (Singular) | Bin-bo! = Listen (Plural)\n• Xuán-ak! = Read (Singular) | Xuán-bo! = Read (Plural)",
                    examples = listOf(
                        GrammarExample("Kanna báṭ-e bin-ak", "کنا باٹے بِنک", "Listen to my word!", "Bin-ak: imperative singular of 'bin-ing' (to hear)."),
                        GrammarExample("Shahr-e hin-bo!", "شہرے ہِنبو!", "Go to the city (you all)!", "Hin-bo: imperative plural of 'hin-ing' (to go).")
                    )
                ),
                GrammarRule(
                    title = "Weak vs Strong Verbs",
                    description = "• Class I (Regular/Weak): Roots that form their past tense simply by adding '-ē' (e.g. Xuán-ing ➔ Xuán-ē).\n• Class II (Consonantal roots): Roots ending in liquids or nasals that take dental past suffixes (e.g. Xal-ing ➔ Xalk).\n• Class III (Irregular/Strong): Highly archaic verbs with suppletive roots (e.g. Banning [to come] ➔ Past: Bass; Tining [to give] ➔ Past: Tiss).",
                    examples = listOf(
                        GrammarExample("Ó bass", "او بس", "He came", "Banning (to come) has the strong past stem 'bass'."),
                        GrammarExample("Ó tiss", "او تس", "He gave", "Tining (to give) has the strong past stem 'tiss'.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq12_1",
                    question = "What universal suffix marks all Brahui infinitives?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-ing", true),
                        QuizOption("o2", "-ak", false),
                        QuizOption("o3", "-bo", false),
                        QuizOption("o4", "-wa", false)
                    ),
                    explanation = "All Brahui infinitives end in '-ing' (e.g. Xuán-ing, Kun-ing, Xal-ing)."
                ),
                QuizQuestion(
                    id = "gq12_2",
                    question = "How do you form the plural imperative ('Do this, you all!')?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Add '-bo' to the verb root", true),
                        QuizOption("o2", "Add '-ak' to the verb root", false),
                        QuizOption("o3", "Add '-ing' to the verb root", false),
                        QuizOption("o4", "Add '-te' to the verb root", false)
                    ),
                    explanation = "'-bo' forms the plural imperative (e.g. Bin-bo! = Listen, you all!)."
                )
            )
        ),

        // Topic 13: Present-Future & Imperfect Tenses
        GrammarTopic(
            id = "gt_present_future",
            title = "Present-Future & Imperfect Tenses",
            titleArabic = "حال و مستقبل و زمانہ ماضی نا استمراری",
            subtitle = "Conjugating ongoing actions and future events",
            category = "Verbs & Conjugation",
            overview = "Like many ancient Dravidian languages, Brahui does not have separate morphological tenses for present and future: a single composite 'Present-Future' tense serves both for ongoing present reality and future intention. To describe habitual or prolonged actions in the past, Brahui forms the Imperfect tense with the infix '-asa-'.",
            dravidianHeritageNote = "The combination of present and future into a single tense form is a classic archaic Dravidian trait noted by Caldwell and Bray.",
            rules = listOf(
                GrammarRule(
                    title = "The Present-Future Person Endings",
                    description = "Attached to the verb root with connecting vowel '-i-':\n• 1st Sing: '-va' / '-wa' ➔ Í xuán-i-va (I read / I will read)\n• 2nd Sing: '-sa' ➔ Ní xuán-i-sa (You read / You will read)\n• 3rd Sing: '-k' / '-ik' ➔ Ó xuán-ik (He/She reads / He will read)\n• 1st Plur: '-na' ➔ Nan xuán-i-na (We read / We will read)\n• 2nd Plur: '-re' ➔ Num xuán-i-re (You all read / You will read)\n• 3rd Plur: '-ra' ➔ Ofk xuán-i-ra (They read / They will read)",
                    examples = listOf(
                        GrammarExample("Í aino dír tasha-wa", "ای اینو دیر تشوا", "I will drink water today", "Tasha-wa: 1st person singular present-future."),
                        GrammarExample("Ó pega bare-ik", "او پیگاہ بریک", "He will come tomorrow", "Bare-ik: 3rd person singular present-future of 'banning' (to come)."),
                        GrammarExample("Nan sabaq-e xuánina", "نن سبقے خوانینہ", "We are studying the lesson", "Xuánina: 1st person plural.")
                    )
                ),
                GrammarRule(
                    title = "The Imperfect Tense with '-asa-'",
                    description = "Formed by inserting the imperfect continuous marker '-asa-' followed by past personal suffixes:\n• Í xuán-asa-ṭ = I was reading / I used to read\n• Ní xuán-asa-s = You were reading\n• Ó xuán-as-a = He was reading",
                    examples = listOf(
                        GrammarExample("Í har de shahr-e hin-asa-ṭ", "ای ہر دے شہرے ہِنسٹ", "I used to go to the city every day", "Hin-asa-ṭ: habitual/continuous past.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq13_1",
                    question = "What is the 3rd person singular suffix in the Present-Future tense?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-ik / -k", true),
                        QuizOption("o2", "-va", false),
                        QuizOption("o3", "-sa", false),
                        QuizOption("o4", "-re", false)
                    ),
                    explanation = "'-ik' or '-k' marks the 3rd person singular (e.g. Ó xuán-ik = He reads / will read)."
                ),
                QuizQuestion(
                    id = "gq13_2",
                    question = "What infix marks the continuous/habitual Imperfect tense in 'Xuán-asa-ṭ'?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-asa-", true),
                        QuizOption("o2", "-ing-", false),
                        QuizOption("o3", "-te-", false),
                        QuizOption("o4", "-if-", false)
                    ),
                    explanation = "'-asa-' generates the continuous past / imperfect tense."
                )
            )
        ),

        // Topic 14: Past Tense Formations & Person Endings
        GrammarTopic(
            id = "gt_past_tense",
            title = "The Past Tense Paradigm",
            titleArabic = "زمانہ ماضی مطلق و اعراب آک",
            subtitle = "Past formative vowels and the 6 person terminations",
            category = "Verbs & Conjugation",
            overview = "The past tense in Brahui represents the cornerstone of verbal morphology. A past tense stem is formed by appending a past marker (frequently '-ē-', '-is-', or dental modifications) followed by a set of personal endings distinct from the present tense.",
            dravidianHeritageNote = "The dental and retroflex past markers (-t-, -d-, -s-) in Brahui strongly correspond to Dravidian past tense morphophonemics.",
            rules = listOf(
                GrammarRule(
                    title = "Past Tense Personal Endings",
                    description = "• 1st Sing: '-ṭ' ➔ Xuán-ē-ṭ (I read)\n• 2nd Sing: '-s' ➔ Xuán-ē-s (You read)\n• 3rd Sing: '-e' or '-(zero)' ➔ Xuán-ē (He/She read) / Xalk (He struck)\n• 1st Plur: '-n' ➔ Xuán-ē-n (We read)\n• 2nd Plur: '-re' ➔ Xuán-ē-re (You all read)\n• 3rd Plur: '-r' ➔ Xuán-ē-r (They read)",
                    examples = listOf(
                        GrammarExample("Í kitáb-e xuánēṭ", "ای کتابے خواناٹ", "I read the book", "Xuán-ē-ṭ: root 'xuán' + past '-ē-' + 1st sing '-ṭ'."),
                        GrammarExample("Num mash-e xanēre", "نم مشے خنیرے", "You all saw the mountain", "Xan-ē-re: 2nd plural past ending."),
                        GrammarExample("Ofk shahr-án bass-ur", "اوفک شہر آن بسُر", "They came from the city", "Bass-ur: 3rd plural past ending on strong root 'bass'.")
                    )
                ),
                GrammarRule(
                    title = "Key Irregular Past Stems from Bray's Canon",
                    description = "• Banning (to come) ➔ Past: Bass- (Ó bass = He came)\n• Tining (to give) ➔ Past: Tiss- (Ó tiss = He gave)\n• Kanning (to do) ➔ Past: Kare- (Ó kare = He did)\n• Hining (to go) ➔ Past: Hiná- (Ó hiná = He went)\n• Xaling (to strike) ➔ Past: Xalk- (Ó xalk = He struck)",
                    examples = listOf(
                        GrammarExample("Báwa-ka kárēm kare", "باوہ کہ کاریم کرے", "My father did the work", "Kanning becomes 'kare' in 3rd person past."),
                        GrammarExample("Kane dīr tiss", "کنے دیر تس", "He gave me water", "Tining becomes 'tiss' in past tense.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq14_1",
                    question = "What is the 1st person singular past ending ('I did...')?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-ṭ", true),
                        QuizOption("o2", "-va", false),
                        QuizOption("o3", "-ik", false),
                        QuizOption("o4", "-bo", false)
                    ),
                    explanation = "'-ṭ' is the invariable 1st person singular past termination (e.g. Xuán-ē-ṭ = I read)."
                ),
                QuizQuestion(
                    id = "gq14_2",
                    question = "What is the past tense form of 'Banning' (to come) for 'He came'?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Bass", true),
                        QuizOption("o2", "Bannē", false),
                        QuizOption("o3", "Bannik", false),
                        QuizOption("o4", "Tiss", false)
                    ),
                    explanation = "'Bass' is the authentic strong past form of 'banning' (to come)."
                )
            )
        ),

        // Topic 15: Perfect & Pluperfect Compound Tenses
        GrammarTopic(
            id = "gt_perfect_pluperfect",
            title = "Compound Tenses: Perfect & Pluperfect",
            titleArabic = "ماضی قریب (مکمل) و ماضی بعید",
            subtitle = "Auxiliary verbs expressing completed actions",
            category = "Verbs & Conjugation",
            overview = "To distinguish between an action simply completed in the past ('He went') and an action whose effect persists in the present ('He has gone') or preceded another past event ('He had gone'), Brahui builds elegant compound tenses combining the past participle with the auxiliary substantive verb.",
            dravidianHeritageNote = "Periphrastic tense formation using past participles combined with auxiliary 'be' is a structural pillar shared across all Dravidian languages.",
            rules = listOf(
                GrammarRule(
                    title = "The Perfect Tense (Present Completion)",
                    description = "Formed by taking the past base and appending the present auxiliary verb endings (-uṭ, -us, -e, -un, -ure, -uno):\n• Í bass-uṭ = I have come (lit. I am having come)\n• Ní bass-us = You have come\n• Ó bass-e = He has come\n• Nan bass-un = We have come\n• Num bass-ure = You all have come\n• Ofk bass-uno = They have come",
                    examples = listOf(
                        GrammarExample("Í dāre bass-uṭ", "ای دارے بسُٹ", "I have arrived here", "Bass-uṭ: past stem 'bass' + auxiliary '-uṭ' (I am)."),
                        GrammarExample("Ó kitáb-e xuán-e-e", "او کتابے خوانِئے", "He has read the book", "Xuán-e-e: completed action with present relevance.")
                    )
                ),
                GrammarRule(
                    title = "The Pluperfect Tense (Past Completion Before Past)",
                    description = "Formed by appending the past auxiliary verb (-as-uṭ, -as-us, -as, -as-un, -as-ure, -as-ur) to the past base:\n• Í bass-as-uṭ = I had come\n• Ní bass-as-us = You had come\n• Ó bass-as = He had come\n• Nan bass-as-un = We had come",
                    examples = listOf(
                        GrammarExample("Ó dárang hin-as", "او دارنگ ہِنس", "He had departed yesterday", "Hin-as: pluperfect 3rd person singular.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq15_1",
                    question = "How do you say 'I have come' in the Perfect tense?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Bass-uṭ", true),
                        QuizOption("o2", "Bass-as-uṭ", false),
                        QuizOption("o3", "Bann-i-va", false),
                        QuizOption("o4", "Bass-ē-ṭ", false)
                    ),
                    explanation = "'Bass-uṭ' is the Perfect tense (past base 'bass' + present auxiliary '-uṭ')."
                ),
                QuizQuestion(
                    id = "gq15_2",
                    question = "What does the auxiliary infix '-as-' indicate in 'Bass-as-uṭ'?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Pluperfect tense ('I had come')", true),
                        QuizOption("o2", "Future intention", false),
                        QuizOption("o3", "Negative command", false),
                        QuizOption("o4", "Passive voice", false)
                    ),
                    explanation = "'-as-' indicates the past auxiliary, forming the Pluperfect ('had done')."
                )
            )
        ),

        // Topic 16: Negative Verb Conjugation (Hallmark of Brahui)
        GrammarTopic(
            id = "gt_verbs_negative",
            title = "The Negative Verb System",
            titleArabic = "افعال نا منفی گردان نا بے درور نظام",
            subtitle = "Brahui's world-famous negative verbal infixes (-pa-, -par-, -tau-)",
            category = "Verbs & Conjugation",
            overview = "One of the linguistic marvels of the Brahui language celebrated in Bray's grammar is that negation is not expressed by an external word ('not', 'nahin', 'ne...pas'). Instead, Brahui embeds negation into the very anatomy of the verb root itself via negative infixes! The verb has two complete parallel conjugation systems: Affirmative and Negative.",
            dravidianHeritageNote = "The morphological negative verb without an auxiliary particle is an exclusive Dravidian structural hallmark found nowhere else in South Asia or the Middle East.",
            rules = listOf(
                GrammarRule(
                    title = "Present-Future Negative Conjugation with '-par-' / '-pa-'",
                    description = "Compare Affirmative vs Negative:\n• Affirmative: Bin-i-va (I will hear)\n• Negative: Bin-par-a (I will not hear / I do not hear)\n\n• Affirmative: Bin-ik (He hears)\n• Negative: Bin-p-ak (He does not hear)\n\n• Affirmative: Hin-i-na (We will go)\n• Negative: Hin-par-na (We will not go)",
                    examples = listOf(
                        GrammarExample("Í shahr-e hin-par-a", "ای شہرے ہِن پرا", "I will not go to the city", "Hin (go) + negative infix '-par-' + 1st person '-a'."),
                        GrammarExample("Ó dád kun-p-ak", "او داد کُنپک", "He does not eat this", "Kun (eat) + negative '-p-' + 3rd person '-ak'.")
                    )
                ),
                GrammarRule(
                    title = "Past Negative Conjugation with '-tau-'",
                    description = "In the past tense, negation is marked by the invariant negative formative '-tau-':\n• Bin-tau-ṭ = I did not hear\n• Bin-tau-s = You did not hear\n• Bin-tau = He/She did not hear\n• Bin-tau-n = We did not hear",
                    examples = listOf(
                        GrammarExample("Ó nán kun-tau", "او نان کُنتو", "He did not eat bread", "Kun (eat) + past negative '-tau' (3rd person singular)."),
                        GrammarExample("Í óde xan-tau-ṭ", "ای اودے خنتوٹ", "I did not see him", "Xan (see) + '-tau-' + 1st person '-ṭ'.")
                    )
                ),
                GrammarRule(
                    title = "The Prohibitive (Negative Imperative) with '-pa' & '-pobo'",
                    description = "To issue a negative command ('Do not do this!'), append '-pa' (Singular) and '-pobo' (Plural):\n• Bin-pa! = Do not listen (Singular)\n• Bin-pobo! = Do not listen (Plural)\n• Hin-pa! = Do not go! | Hin-pobo! = Do not go (you all)!",
                    examples = listOf(
                        GrammarExample("Dāre hin-pa!", "دارے ہِنپہ!", "Do not go there!", "Hin (go) + negative imperative '-pa'."),
                        GrammarExample("Dúghí kar-pobo!", "دروغی کرپوبو!", "Do not tell lies (you all)!", "Kar (do) + plural prohibitive '-pobo'.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq16_1",
                    question = "How is negation expressed in Brahui verbs?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Through embedded negative infixes (-par-, -tau-, -pa-)", true),
                        QuizOption("o2", "Only with an external word 'no' at the start", false),
                        QuizOption("o3", "By rising voice intonation", false),
                        QuizOption("o4", "By repeating the noun twice", false)
                    ),
                    explanation = "Brahui verbs have a complete intrinsic negative conjugation incorporating infixes directly into the stem."
                ),
                QuizQuestion(
                    id = "gq16_2",
                    question = "How do you command a group of people: 'Do not go!'?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Hin-pobo!", true),
                        QuizOption("o2", "Hin-pa!", false),
                        QuizOption("o3", "Hin-tau-re", false),
                        QuizOption("o4", "Hin-bo!", false)
                    ),
                    explanation = "'-pobo' forms the plural prohibitive / negative imperative (Hin-pobo! = Do not go, you all!)."
                )
            )
        ),

        // Topic 17: Potential Mood, Conditional Clauses & Optative
        GrammarTopic(
            id = "gt_moods_conditional",
            title = "Potential, Conditional & Optative Moods",
            titleArabic = "امکانی، شرطی و دعائیہ صیغہ غاک",
            subtitle = "Expressing possibility (-o-), conditional clauses (Aga... -á), and wishes",
            category = "Verbs & Conjugation",
            overview = "Brahui verbs adapt to nuances of attitude and certainty through dedicated modal infixes. The Potential mood denotes ability or possibility ('I may read'); the Conditional conveys hypothetical scenarios ('If he were to come'); and the Optative expresses traditional prayers, blessings, and solemn wishes.",
            dravidianHeritageNote = "Conditional structures tied to conditional verbal participles and modal suffixes represent classic Dravidian syntax.",
            rules = listOf(
                GrammarRule(
                    title = "The Potential Mood with '-o-'",
                    description = "Formed by inserting '-o-' between the root and personal endings:\n• Í xuán-o-wa = I may read / I can possibly read\n• Ó bar-o-e = He might arrive\n• Nan hin-o-na = We might go",
                    examples = listOf(
                        GrammarExample("Pega pír bar-o-e", "پیگاہ پیر بروئِے", "Rain might come tomorrow", "Bar-o-e: potential mood expressing possibility."),
                        GrammarExample("Í dád kán-o-wa", "ای داد کانووا", "I might be able to do this", "Kán-o-wa: potential form of 'kanning'.")
                    )
                ),
                GrammarRule(
                    title = "Conditional Sentences with 'Aga' & '-á'",
                    description = "Brahui introduces the condition with 'Aga' (if) and attaches the past conditional suffix '-á' to the verb in the conditional protasis clause:\n• Formula: Aga + [Condition + '-á'], [Result Verb]\n• Aga ó bare-á, í káva = If he comes, I will go.",
                    examples = listOf(
                        GrammarExample("Aga ní barē-s-á, í ne xanasaṭ", "اگر نی بریساء، ای نے خنسٹ", "If you had come, I would have seen you", "Past conditional clause expressing unfulfilled hypothetical condition.")
                    )
                ),
                GrammarRule(
                    title = "The Optative Mood (Blessings & Wishes)",
                    description = "Used in benedictions, polite requests, and invocations:\n• Xudá ne sharr kar-e! = May God grant you wellness!\n• Dēr bāz xuán-in! = May they read much!",
                    examples = listOf(
                        GrammarExample("Xudá ne salámat tē!", "خدا نے سلامت تِئے!", "May God keep you safe!", "Optative subjunctive used in formal Balochistani greetings.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq17_1",
                    question = "What mood is expressed by the infix '-o-' in 'Bar-o-e' (He might come)?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Potential Mood (Possibility)", true),
                        QuizOption("o2", "Past Negative", false),
                        QuizOption("o3", "Plural Imperative", false),
                        QuizOption("o4", "Instrumental case", false)
                    ),
                    explanation = "'-o-' generates the Potential mood indicating capability or probability."
                ),
                QuizQuestion(
                    id = "gq17_2",
                    question = "How are conditional clauses ('If...') introduced in Brahui?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "With 'Aga' and the conditional suffix '-á'", true),
                        QuizOption("o2", "Only by reversing the sentence order", false),
                        QuizOption("o3", "With the suffix '-as' only", false),
                        QuizOption("o4", "By doubling the pronoun", false)
                    ),
                    explanation = "'Aga' (if) combined with the conditional verb marker '-á' constructs conditional statements."
                )
            )
        ),

        // Topic 18: Passive Voice & Causative Verbs
        GrammarTopic(
            id = "gt_passive_causative",
            title = "Passive Voice & Causative Verbs",
            titleArabic = "مجہول اور متعدی (سببیت) صیغہ غاک",
            subtitle = "The passive marker -ing- and causative formatives -if- and -ring-",
            category = "Verbs & Conjugation",
            overview = "Brahui verbs readily shift valence. To convert an active transitive verb into the Passive voice ('to be struck'), the formative infix '-ing-' is suffixed to the verbal base. To convert an intransitive verb into a transitive or Causative verb ('to cause someone to read / to teach'), Brahui suffixes '-if-' or '-ring-'.",
            dravidianHeritageNote = "Causative morphology in -vi- / -pi- / -ip- is an ancient Proto-Dravidian system corresponding directly to Brahui '-if-'.",
            rules = listOf(
                GrammarRule(
                    title = "The Passive Voice with '-ing-'",
                    description = "Attach '-ing-' directly to the root before tense and person markers:\n• Active: Xal-ing (to strike) ➔ Passive: Xal-ing-ing (to be struck)\n• Active: Í xal-i-va (I strike) ➔ Passive: Í xal-ing-i-va (I am struck)\n• Active: Ó xalk (He struck) ➔ Passive: Ó xal-ing-á (He was struck)",
                    examples = listOf(
                        GrammarExample("Kitáb xuán-ing-ik", "کتاب خوانِنگِک", "The book is being read", "Xuán (read) + -ing- (passive) + -ik (3rd sing present)."),
                        GrammarExample("Bandagh xal-ing-á", "بندغ خلِنگا", "The man was struck", "Passive past tense.")
                    )
                ),
                GrammarRule(
                    title = "Causative Verbs with '-if-'",
                    description = "Attach '-if-' to make someone else perform the action:\n• Xuán-ing (to read) ➔ Xuán-if-ing (to teach / cause to read)\n• Tash-ing (to drink) ➔ Tash-if-ing (to cause to drink / give a drink)\n• Ras-ēng-ing (to arrive) ➔ Ras-ēf-ing (to deliver / send)",
                    examples = listOf(
                        GrammarExample("Ustád māte xuán-if-ik", "استاد ماتے خوانفِک", "The teacher teaches (causes to read) the boys", "Xuán-if-ik: causative verb in the present-future."),
                        GrammarExample("Dāde rasēf-ak", "دادے رسِیفک", "Deliver this!", "Imperative of causative 'rasēfing'.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq18_1",
                    question = "Which infix transforms an active verb into the Passive Voice in Brahui?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "-ing-", true),
                        QuizOption("o2", "-if-", false),
                        QuizOption("o3", "-par-", false),
                        QuizOption("o4", "-to-", false)
                    ),
                    explanation = "'-ing-' inserted into the verbal base produces the Passive Voice (e.g. Xal-ing-ing = to be struck)."
                ),
                QuizQuestion(
                    id = "gq18_2",
                    question = "What meaning does '-if-' add in 'Xuán-if-ing' compared to 'Xuán-ing' (to read)?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Causative: To cause to read / to teach", true),
                        QuizOption("o2", "Negative: To refuse to read", false),
                        QuizOption("o3", "Past tense: He read yesterday", false),
                        QuizOption("o4", "Plural marker", false)
                    ),
                    explanation = "'-if-' creates causative verbs ('to make/cause someone to do the action')."
                )
            )
        ),

        // Topic 19: Postpositions & Case Governance
        GrammarTopic(
            id = "gt_postpositions",
            title = "Postpositions & Syntactic Governance",
            titleArabic = "حروفِ معنوی (حروفِ ربط نا پد اوارہ غاک)",
            subtitle = "Why Brahui uses postpositions (never prepositions) and which cases they govern",
            category = "Syntax & Structure",
            overview = "In strict accordance with Dravidian syntax, Brahui contains NO prepositions. Relational concepts expressed in English by prepositions ('under', 'after', 'for the sake of', 'in front of') are conveyed exclusively by POSTPOSITIONS that follow the noun. Furthermore, each postposition requires its dependent noun to take a specific case (usually Genitive or Ablative).",
            dravidianHeritageNote = "All Dravidian languages exclusively use postpositions. Prepositions are grammatically impossible in Proto-Dravidian sentence structure.",
            rules = listOf(
                GrammarRule(
                    title = "Genitive-Governing Postpositions",
                    description = "These postpositions require the preceding noun to take the Genitive case ending '-na':\n• Bábat = Concerning / About (Kanna báwa-na bábat = Concerning my father)\n• Ziá = Upon / Above (Mash-na ziá = Upon the mountain)\n• Món-ṭí = In front of (Urá-na món-ṭí = In front of the house)\n• Tah-ṭí = Inside / Beneath (Dír-na tah-ṭí = Under the water)\n• Xátir-án = For the sake of (Ne-na xátir-án = For your sake)",
                    examples = listOf(
                        GrammarExample("Urá-na món-ṭí ófán-o drashtas e", "اُرا نا مونٹی اوفانو درختس ہے", "In front of the house there is a tree", "Urá-na (genitive) + món-ṭí (postposition)."),
                        GrammarExample("Kanna kárēm-na bábat pán", "کنا کاریم نا بابت پان", "Speak concerning my work", "Kárēm-na (genitive) + bábat (postposition).")
                    )
                ),
                GrammarRule(
                    title = "Ablative-Governing Postpositions",
                    description = "These postpositions follow a noun inflected in the Ablative case '-án':\n• Gud = After / Afterward (Shash de-án gud = After six days)\n• Pad = Behind / Subsequent to (Kanna pad-án = Behind me)\n• Bē = Without (Dír-án bē = Without water)",
                    examples = listOf(
                        GrammarExample("Sabaq-án gud nan hin-o-na", "سبق آن گد نن ہِنونا", "After the lesson we will go", "Sabaq-án (ablative) + gud (postposition)."),
                        GrammarExample("Dír-án bē kasas mash-ṭí ma-f-ak", "دیر آن بے کسس مشٹی مفک", "Without water no one can live in the mountain", "Dír-án (ablative) + bē (without).")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq19_1",
                    question = "Where do relational markers like 'inside' or 'after' appear relative to the noun in Brahui?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Strictly AFTER the noun (as postpositions)", true),
                        QuizOption("o2", "Strictly BEFORE the noun (as prepositions)", false),
                        QuizOption("o3", "Always attached to the verb only", false),
                        QuizOption("o4", "At the beginning of the sentence only", false)
                    ),
                    explanation = "Brahui uses postpositions exclusively, placing relational words after the inflected noun."
                ),
                QuizQuestion(
                    id = "gq19_2",
                    question = "Which case ending must accompany the postposition 'Gud' (after)?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Ablative (-án)", true),
                        QuizOption("o2", "Locative (-ṭí)", false),
                        QuizOption("o3", "Nominative", false),
                        QuizOption("o4", "Instrumental (-aṭ)", false)
                    ),
                    explanation = "'Gud' governs the Ablative case: e.g. Sabaq-án gud (after the lesson)."
                )
            )
        ),

        // Topic 20: Sentence Syntax: SOV Order, Concord & Word Flow
        GrammarTopic(
            id = "gt_syntax_sov",
            title = "Sentence Order: SOV & Syntactic Concord",
            titleArabic = "جملہ نا جوڑشت (فاعل، مفعول، فعل و مطابقت)",
            subtitle = "Subject-Object-Verb architecture, adjective concord, and head-final flow",
            category = "Syntax & Structure",
            overview = "Brahui syntax obeys the universal head-final principle characteristic of the Dravidian family. The basic sentence structure is rigidly Subject - Object - Verb (SOV). The inflected verb serves as the anchor and culmination of the sentence, standing firmly at the end. Modifiers invariably precede the words they qualify.",
            dravidianHeritageNote = "The strict SOV typology, modifier-head ordering, and absence of verb-initial constructions firmly link Brahui to its Dravidian sisters.",
            rules = listOf(
                GrammarRule(
                    title = "The SOV Formula & Clause Architecture",
                    description = "Formula: [Subject] + [Indirect Object] + [Direct Object] + [Adverbs] + [Main Verb]\n\n• Subject precedes object: 'Í [S] kitáb-e [O] xuána-wa [V]'\n• Adjectives precede nouns: 'Sharr-o bandaghas'\n• Genitives precede possessed nouns: 'Báwa-na urá'\n• Subordinate clauses precede the main clause",
                    examples = listOf(
                        GrammarExample("Í [S] shahr-e [O] hin-i-va [V]", "ای شہرے ہِنِوا", "I will go to the city", "Standard SOV sentence: Subject (Í) + Object (shahr-e) + Verb (hin-i-va)."),
                        GrammarExample("Chunakk-o már [S] dīr [O] huting-ik [V]", "چنکو مار دیر ہتِنگِک", "The little boy brings water", "Attributive adjective precedes noun; verb remains anchored at end.")
                    )
                ),
                GrammarRule(
                    title = "Subject-Verb Concord and Collective Agreement",
                    description = "The verb strictly agrees with the subject in person and number:\n• Singular Subject ➔ Singular Verb: 'Már bass' (The son came)\n• Plural Subject ➔ Plural Verb: 'Márt bass-ur' (The sons came)\n• Collective nouns take plural verbs when active individuals are emphasized: 'Bandagh-ák kárēm-e kar-ē-r' (The people did the work).",
                    examples = listOf(
                        GrammarExample("Nan sabaq-e púrú kar-ē-n", "نن سبقے پورو کرین", "We finished the lesson", "Plural subject 'nan' matches 1st person plural past ending '-n'.")
                    )
                )
            ),
            quickQuiz = listOf(
                QuizQuestion(
                    id = "gq20_1",
                    question = "Where does the verb appear in a normal Brahui sentence?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "At the very end of the sentence (SOV)", true),
                        QuizOption("o2", "At the beginning (VSO)", false),
                        QuizOption("o3", "Between Subject and Object (SVO)", false),
                        QuizOption("o4", "In random positions", false)
                    ),
                    explanation = "Brahui strictly adheres to Dravidian SOV syntax, positioning the verb at the very end of the clause."
                ),
                QuizQuestion(
                    id = "gq20_2",
                    question = "In Brahui, does an adjective appear before or after the noun it describes?",
                    type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                    options = listOf(
                        QuizOption("o1", "Before the noun (with an attributive suffix like -o or -a)", true),
                        QuizOption("o2", "Always after the noun", false),
                        QuizOption("o3", "At the end of the sentence after the verb", false),
                        QuizOption("o4", "Before the subject pronoun only", false)
                    ),
                    explanation = "Modifiers precede their head nouns in Brahui (e.g. Sharr-o bandaghas = a good man)."
                )
            )
        )
    )
}
