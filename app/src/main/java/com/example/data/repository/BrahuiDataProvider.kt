package com.example.data.repository

import com.example.data.model.*

object BrahuiDataProvider {

    val alphabetLetters: List<AlphabetLetter> = listOf(
        AlphabetLetter(
            letterArabic = "ا / آ",
            letterRoman = "A / Á",
            soundIpa = "/a/ , /aː/",
            description = "Short 'a' as in 'about', long 'á' as in 'father'. Crucial vowel distinction.",
            isUniqueToBrahui = false,
            exampleWordRoman = "Asiṭ (One) / Áxir (Finally)",
            exampleWordArabic = "اسِٹ / آخِر",
            exampleWordEnglish = "One / Finally"
        ),
        AlphabetLetter(
            letterArabic = "ایـ",
            letterRoman = "I / Í",
            soundIpa = "/i/ , /iː/",
            description = "Short 'i' as in 'bit', long 'í' as in 'machine'.",
            isUniqueToBrahui = false,
            exampleWordRoman = "Ílum (Brother) / Í (I, me)",
            exampleWordArabic = "ایلم / ای",
            exampleWordEnglish = "Brother / I"
        ),
        AlphabetLetter(
            letterArabic = "او",
            letterRoman = "U / Ú / O / Ó",
            soundIpa = "/u/ , /uː/ , /oː/",
            description = "Short 'u' as in 'put', long 'ú' as in 'moon', 'ó' as in 'boat'.",
            isUniqueToBrahui = false,
            exampleWordRoman = "Urá (House) / Úre (You are)",
            exampleWordArabic = "اُرا / اُرے",
            exampleWordEnglish = "House / You are"
        ),
        AlphabetLetter(
            letterArabic = "ڂ / ل",
            letterRoman = "Ł / ł",
            soundIpa = "/ɬ/",
            description = "Voiceless alveolar lateral fricative. The signature Dravidian-Brahui sound! Pronounced by blowing air around the sides of the tongue like Welsh 'll'.",
            isUniqueToBrahui = true,
            exampleWordRoman = "Beł (Gazelle) / Páł (Milk)",
            exampleWordArabic = "بیڂ / پاڂ",
            exampleWordEnglish = "Gazelle / Milk"
        ),
        AlphabetLetter(
            letterArabic = "ݪ / ڑ",
            letterRoman = "Ļ / ḷ",
            soundIpa = "/ɭ/ or /ɽ/",
            description = "Retroflex lateral or flap. Tongue curls back touching the hard palate.",
            isUniqueToBrahui = true,
            exampleWordRoman = "Tóḷ (Beat/Hit) / Píḷ (Squeeze)",
            exampleWordArabic = "توݪ / پیݪ",
            exampleWordEnglish = "Strike / Squeeze"
        ),
        AlphabetLetter(
            letterArabic = "ٹ",
            letterRoman = "Ṭ / ṭ",
            soundIpa = "/ʈ/",
            description = "Voiceless retroflex stop. Made with curled tongue against the roof of mouth.",
            isUniqueToBrahui = false,
            exampleWordRoman = "Asiṭ (One) / Báṭ (Mouth)",
            exampleWordArabic = "اسِٹ / باٹ",
            exampleWordEnglish = "One / Mouth"
        ),
        AlphabetLetter(
            letterArabic = "ڈ",
            letterRoman = "Ḍ / ḍ",
            soundIpa = "/ɖ/",
            description = "Voiced retroflex stop. Harder 'd' pronounced with tongue tip curled back.",
            isUniqueToBrahui = false,
            exampleWordRoman = "Daghár (Earth/Soil)",
            exampleWordArabic = "دغار",
            exampleWordEnglish = "Earth, soil"
        ),
        AlphabetLetter(
            letterArabic = "خ",
            letterRoman = "X / x",
            soundIpa = "/x/",
            description = "Voiceless velar fricative, like Scottish 'loch' or German 'Bach'.",
            isUniqueToBrahui = false,
            exampleWordRoman = "Xán (Eye) / Xar (Sheep)",
            exampleWordArabic = "خان / خر",
            exampleWordEnglish = "Eye / Sheep"
        ),
        AlphabetLetter(
            letterArabic = "غ",
            letterRoman = "Gh / gh",
            soundIpa = "/ɣ/",
            description = "Voiced velar fricative, deep throat sound similar to French 'r'.",
            isUniqueToBrahui = false,
            exampleWordRoman = "Daghár (Land) / Jámagh (Shirt)",
            exampleWordArabic = "دغار / جامغ",
            exampleWordEnglish = "Land / Shirt"
        )
    )

    val vocabularyList: List<BrahuiWord> = listOf(
        // Basics & Greetings
        BrahuiWord(
            id = "w_salam",
            roman = "Salám",
            arabic = "سلام",
            english = "Hello / Peace",
            category = "Basics",
            pronunciationNote = "Sah-laam",
            exampleSentenceRoman = "Salám, ílum!",
            exampleSentenceArabic = "سلام، ایلم!",
            exampleSentenceEnglish = "Hello, brother!",
            linguisticNote = "Universal greeting shared across Balochistan."
        ),
        BrahuiWord(
            id = "w_jor_ure",
            roman = "Jór ure?",
            arabic = "جوڑ اُرے؟",
            english = "How are you? (Are you well?)",
            category = "Basics",
            pronunciationNote = "Jor oo-reh?",
            exampleSentenceRoman = "Salám báwa, jór ure?",
            exampleSentenceArabic = "سلام باوہ، جوڑ اُرے؟",
            exampleSentenceEnglish = "Hello father, are you well?",
            linguisticNote = "'Jór' means healthy/intact, 'ure' is 2nd-person present 'you are'."
        ),
        BrahuiWord(
            id = "w_shar_ut",
            roman = "Shar ut",
            arabic = "شر اُٹ",
            english = "I am fine / good",
            category = "Basics",
            pronunciationNote = "Shar oot",
            exampleSentenceRoman = "Í shar ut, mehrbání.",
            exampleSentenceArabic = "ای شر اُٹ، مہربانی۔",
            exampleSentenceEnglish = "I am fine, thank you.",
            linguisticNote = "'Shar' = good, '-ut' = 1st person singular copula 'I am'."
        ),
        BrahuiWord(
            id = "w_mehrbani",
            roman = "Mehrbání",
            arabic = "مہربانی",
            english = "Thank you",
            category = "Basics",
            pronunciationNote = "Mehr-bah-nee",
            exampleSentenceRoman = "Báz mehrbání na.",
            exampleSentenceArabic = "باز مہربانی نا۔",
            exampleSentenceEnglish = "Many thanks to you."
        ),
        BrahuiWord(
            id = "w_nammi",
            roman = "Nammí",
            arabic = "نمی",
            english = "You're welcome / No trouble",
            category = "Basics",
            pronunciationNote = "Nahm-mee",
            exampleSentenceRoman = "Kas ant af, nammí.",
            exampleSentenceArabic = "کس انت اف، نمی۔",
            exampleSentenceEnglish = "It is nothing, you are welcome."
        ),
        BrahuiWord(
            id = "w_na_pin_ant_e",
            roman = "Na pin ant e?",
            arabic = "نا پِن انت ہے؟",
            english = "What is your name?",
            category = "Basics",
            pronunciationNote = "Nah pin ahnt eh?",
            exampleSentenceRoman = "Ílum, na pin ant e?",
            exampleSentenceArabic = "ایلم، نا پِن انت ہے؟",
            exampleSentenceEnglish = "Brother, what is your name?",
            linguisticNote = "'Pin' is the ancient Dravidian root for name (cognate to Tamil 'peyar' / South Dravidian *pen)."
        ),
        BrahuiWord(
            id = "w_kanna_pin",
            roman = "Kanna pin...",
            arabic = "کنا پِن...",
            english = "My name is...",
            category = "Basics",
            pronunciationNote = "Kahn-nah pin...",
            exampleSentenceRoman = "Kanna pin Mirwais e.",
            exampleSentenceArabic = "کنا پِن میرویس ہے۔",
            exampleSentenceEnglish = "My name is Mirwais."
        ),
        BrahuiWord(
            id = "w_hao",
            roman = "Hao / Ao",
            arabic = "ہو / آؤ",
            english = "Yes",
            category = "Basics",
            pronunciationNote = "Hao",
            exampleSentenceRoman = "Hao, í kas e sahí ut.",
            exampleSentenceArabic = "ہو، ای کس ہے سہی اُٹ۔",
            exampleSentenceEnglish = "Yes, I understand."
        ),
        BrahuiWord(
            id = "w_aha",
            roman = "Ahá",
            arabic = "اہا",
            english = "No",
            category = "Basics",
            pronunciationNote = "Ah-haa",
            exampleSentenceRoman = "Ahá, í hin-par-a.",
            exampleSentenceArabic = "اہا، ای ہِن پرا۔",
            exampleSentenceEnglish = "No, I will not go."
        ),

        // Family & People
        BrahuiWord(
            id = "w_bawa",
            roman = "Báwa",
            arabic = "باوہ",
            english = "Father",
            category = "Family",
            pronunciationNote = "Baa-wah",
            exampleSentenceRoman = "Kanna báwa shahr-aṭí e.",
            exampleSentenceArabic = "کنا باوہ شہرٹی ہے۔",
            exampleSentenceEnglish = "My father is in the city."
        ),
        BrahuiWord(
            id = "w_lumma",
            roman = "Lumma",
            arabic = "لمہ",
            english = "Mother",
            category = "Family",
            pronunciationNote = "Loom-mah",
            exampleSentenceRoman = "Lumma nán bish-ik.",
            exampleSentenceArabic = "لمہ نان بشِک۔",
            exampleSentenceEnglish = "Mother bakes the bread."
        ),
        BrahuiWord(
            id = "w_ilum",
            roman = "Ílum",
            arabic = "ایلم",
            english = "Brother",
            category = "Family",
            pronunciationNote = "Ee-loom",
            exampleSentenceRoman = "Kanna ílum xuán-ik.",
            exampleSentenceArabic = "کنا ایلم خوانِک۔",
            exampleSentenceEnglish = "My brother studies/reads."
        ),
        BrahuiWord(
            id = "w_ir",
            roman = "Ír",
            arabic = "ایر",
            english = "Sister",
            category = "Family",
            pronunciationNote = "Eer",
            exampleSentenceRoman = "Kanna ír urá-ṭí e.",
            exampleSentenceArabic = "کنا ایر اُراٹی ہے۔",
            exampleSentenceEnglish = "My sister is in the house."
        ),
        BrahuiWord(
            id = "w_mar",
            roman = "Már",
            arabic = "مار",
            english = "Son / Boy",
            category = "Family",
            pronunciationNote = "Maar",
            exampleSentenceRoman = "Chunakká már ban!",
            exampleSentenceArabic = "چنکا مار بن!",
            exampleSentenceEnglish = "Little boy, come here!"
        ),
        BrahuiWord(
            id = "w_masir",
            roman = "Masir",
            arabic = "مسِر",
            english = "Daughter / Girl",
            category = "Family",
            pronunciationNote = "Mah-seer",
            exampleSentenceRoman = "Masir dír hating-ik.",
            exampleSentenceArabic = "مسِر دیر ہتِنگِک۔",
            exampleSentenceEnglish = "The daughter brings water."
        ),
        BrahuiWord(
            id = "w_sangat",
            roman = "Sangat",
            arabic = "سنگت",
            english = "Friend / Companion",
            category = "Family",
            pronunciationNote = "Suhn-guht",
            exampleSentenceRoman = "Ó kanna jór-a sangat e.",
            exampleSentenceArabic = "او کنا جوڑا سنگت ہے۔",
            exampleSentenceEnglish = "He is my best friend."
        ),

        // Numbers (Historical Dravidian Roots)
        BrahuiWord(
            id = "w_asit",
            roman = "Asiṭ",
            arabic = "اسِٹ",
            english = "One (1)",
            category = "Numbers",
            pronunciationNote = "Ah-seet",
            exampleSentenceRoman = "Asiṭ kitáb kane et.",
            exampleSentenceArabic = "اسِٹ کتاب کنے ایت۔",
            exampleSentenceEnglish = "Give me one book.",
            linguisticNote = "Pure Dravidian numeral, cognate to Tamil 'ondru' and Telugu 'okati'."
        ),
        BrahuiWord(
            id = "w_irat",
            roman = "Iráṭ",
            arabic = "اِراٹ",
            english = "Two (2)",
            category = "Numbers",
            pronunciationNote = "Ee-raat",
            exampleSentenceRoman = "Kane iráṭ de vél e.",
            exampleSentenceArabic = "کنے اِراٹ دے ویل ہے۔",
            exampleSentenceEnglish = "I need two days.",
            linguisticNote = "Dravidian root cognate to Tamil 'irandu', Telugu 'rendu'."
        ),
        BrahuiWord(
            id = "w_musit",
            roman = "Musiṭ",
            arabic = "مُسِٹ",
            english = "Three (3)",
            category = "Numbers",
            pronunciationNote = "Moo-seet",
            exampleSentenceRoman = "Musiṭ kas bassur.",
            exampleSentenceArabic = "مُسِٹ کس بسُر۔",
            exampleSentenceEnglish = "Three people came.",
            linguisticNote = "Dravidian root cognate to Tamil 'mundru', Kannada 'muru'."
        ),
        BrahuiWord(
            id = "w_char",
            roman = "Chár",
            arabic = "چار",
            english = "Four (4)",
            category = "Numbers",
            pronunciationNote = "Chaar",
            exampleSentenceRoman = "Chár xar charra-ira.",
            exampleSentenceArabic = "چار خر چرائرہ۔",
            exampleSentenceEnglish = "Four sheep are grazing."
        ),
        BrahuiWord(
            id = "w_panch",
            roman = "Panch",
            arabic = "پنج",
            english = "Five (5)",
            category = "Numbers",
            pronunciationNote = "Pahnch",
            exampleSentenceRoman = "Panch de guzaríss.",
            exampleSentenceArabic = "پنج دے گزریس۔",
            exampleSentenceEnglish = "Five days passed."
        ),
        BrahuiWord(
            id = "w_shash",
            roman = "Shash",
            arabic = "شش",
            english = "Six (6)",
            category = "Numbers",
            pronunciationNote = "Shahsh",
            exampleSentenceRoman = "Shash ghanṭa lag-ik.",
            exampleSentenceArabic = "شش گھنٹہ لگِک۔",
            exampleSentenceEnglish = "It takes six hours."
        ),
        BrahuiWord(
            id = "w_dah",
            roman = "Dah",
            arabic = "دہ",
            english = "Ten (10)",
            category = "Numbers",
            pronunciationNote = "Dah",
            exampleSentenceRoman = "Dah rúpae kane et.",
            exampleSentenceArabic = "دہ روپئے کنے ایت۔",
            exampleSentenceEnglish = "Give me ten rupees."
        ),
        BrahuiWord(
            id = "w_bist",
            roman = "Bíst",
            arabic = "بیست",
            english = "Twenty (20)",
            category = "Numbers",
            pronunciationNote = "Beest",
            exampleSentenceRoman = "Bíst sál na ut.",
            exampleSentenceArabic = "بیست سال نا اُٹ۔",
            exampleSentenceEnglish = "I am twenty years old."
        ),

        // Food & Drink
        BrahuiWord(
            id = "w_dir",
            roman = "Dír",
            arabic = "دیر",
            english = "Water",
            category = "Food & Drink",
            pronunciationNote = "Deer",
            exampleSentenceRoman = "Kane dír et, tin ut.",
            exampleSentenceArabic = "کنے دیر ایت، تِن اُٹ۔",
            exampleSentenceEnglish = "Give me water, I am thirsty.",
            linguisticNote = "Direct cognate to Proto-Dravidian *nīr (Tamil 'nīr', Telugu 'nīru')."
        ),
        BrahuiWord(
            id = "w_nan",
            roman = "Nán",
            arabic = "نان",
            english = "Bread / Food",
            category = "Food & Drink",
            pronunciationNote = "Naan",
            exampleSentenceRoman = "Nán kun-en.",
            exampleSentenceArabic = "نان کُن این۔",
            exampleSentenceEnglish = "Let us eat bread."
        ),
        BrahuiWord(
            id = "w_pal",
            roman = "Páł",
            arabic = "پاڂ",
            english = "Milk",
            category = "Food & Drink",
            pronunciationNote = "Paal (with lateral ł sound)",
            exampleSentenceRoman = "Páł tash-is.",
            exampleSentenceArabic = "پاڂ تشیس۔",
            exampleSentenceEnglish = "Drink the milk.",
            linguisticNote = "Proto-Dravidian *pāl (Tamil 'pāl', Malayalam 'pāl'). Features the unique Brahui ł!"
        ),
        BrahuiWord(
            id = "w_chae",
            roman = "Cháe",
            arabic = "چائے",
            english = "Tea",
            category = "Food & Drink",
            pronunciationNote = "Cha-ay",
            exampleSentenceRoman = "Garma-a cháe bash-ikh.",
            exampleSentenceArabic = "گرما چائے بشِخ۔",
            exampleSentenceEnglish = "Hot tea is ready."
        ),
        BrahuiWord(
            id = "w_sujji",
            roman = "Sujjí",
            arabic = "سجی",
            english = "Roasted meat (Sajji)",
            category = "Food & Drink",
            pronunciationNote = "Sooj-jee",
            exampleSentenceRoman = "Balochí sujjí báz xwash e.",
            exampleSentenceArabic = "بلوچی سجی باز خوش ہے۔",
            exampleSentenceEnglish = "Balochi sajji is very delicious."
        ),

        // Nature, Land & Animals
        BrahuiWord(
            id = "w_daghar",
            roman = "Daghár",
            arabic = "دغار",
            english = "Earth / Soil / Land",
            category = "Nature",
            pronunciationNote = "Dah-ghaar",
            exampleSentenceRoman = "Dád nanna daghár e.",
            exampleSentenceArabic = "داد ننا دغار ہے۔",
            exampleSentenceEnglish = "This is our land."
        ),
        BrahuiWord(
            id = "w_mash",
            roman = "Mash",
            arabic = "مش",
            english = "Mountain",
            category = "Nature",
            pronunciationNote = "Mahsh",
            exampleSentenceRoman = "Mash-ák báz barz o.",
            exampleSentenceArabic = "مشاک باز برز او۔",
            exampleSentenceEnglish = "The mountains are very high."
        ),
        BrahuiWord(
            id = "w_bel",
            roman = "Beł",
            arabic = "بیڂ",
            english = "Gazelle / Deer",
            category = "Nature",
            pronunciationNote = "Behl (with voiceless lateral ł)",
            exampleSentenceRoman = "Beł mash-ṭí duzz-ik.",
            exampleSentenceArabic = "بیڂ مشٹی دزِک۔",
            exampleSentenceEnglish = "The gazelle runs in the mountain."
        ),
        BrahuiWord(
            id = "w_xan",
            roman = "Xán",
            arabic = "خان",
            english = "Eye",
            category = "Nature",
            pronunciationNote = "Khaan",
            exampleSentenceRoman = "Xán-te-án dír kash-á.",
            exampleSentenceArabic = "خانتیان دیر کشا۔",
            exampleSentenceEnglish = "Tears fell from the eyes.",
            linguisticNote = "Proto-Dravidian *kaṇ (Tamil 'kaṇ', Kannada 'kaṇṇu')."
        ),
        BrahuiWord(
            id = "w_de",
            roman = "De",
            arabic = "دے",
            english = "Sun / Day",
            category = "Nature",
            pronunciationNote = "Deh",
            exampleSentenceRoman = "De tik tiss.",
            exampleSentenceArabic = "دے تِک تِس۔",
            exampleSentenceEnglish = "The sun has risen."
        ),

        // Everyday Verbs & Actions
        BrahuiWord(
            id = "w_ban",
            roman = "Ban",
            arabic = "بن",
            english = "Come (Imperative)",
            category = "Verbs",
            pronunciationNote = "Buhn",
            exampleSentenceRoman = "Dáre ban, kanna ílum.",
            exampleSentenceArabic = "دارے بن، کنا ایلم۔",
            exampleSentenceEnglish = "Come here, my brother.",
            linguisticNote = "Dravidian *vā (Tamil 'vā', Telugu 'rā')."
        ),
        BrahuiWord(
            id = "w_hin",
            roman = "Hin",
            arabic = "ہِن",
            english = "Go",
            category = "Verbs",
            pronunciationNote = "Hin",
            exampleSentenceRoman = "Shahr-e hin-wa.",
            exampleSentenceArabic = "شہرے ہِنوا۔",
            exampleSentenceEnglish = "I will go to the city."
        ),
        BrahuiWord(
            id = "w_xuan",
            roman = "Xuán",
            arabic = "خوان",
            english = "Read / Learn / Recite",
            category = "Verbs",
            pronunciationNote = "Khwaan",
            exampleSentenceRoman = "Í Brahui xuána-wa.",
            exampleSentenceArabic = "ای براہوئی خوانوا۔",
            exampleSentenceEnglish = "I am learning / reading Brahui."
        ),
        BrahuiWord(
            id = "w_kun",
            roman = "Kun",
            arabic = "کُن",
            english = "Eat",
            category = "Verbs",
            pronunciationNote = "Koon",
            exampleSentenceRoman = "Nán kun!",
            exampleSentenceArabic = "نان کُن!",
            exampleSentenceEnglish = "Eat bread!"
        ),
        BrahuiWord(
            id = "w_bin",
            roman = "Bin",
            arabic = "بِن",
            english = "Listen / Hear",
            category = "Verbs",
            pronunciationNote = "Bin",
            exampleSentenceRoman = "Kanna báṭ-e bin.",
            exampleSentenceArabic = "کنا باٹے بِن۔",
            exampleSentenceEnglish = "Listen to my word.",
            linguisticNote = "Dravidian *vin (Tamil 'vin', Kannada 'kēḷ/vin')."
        ),
        BrahuiWord(
            id = "w_tis",
            roman = "Tis",
            arabic = "تِس",
            english = "Gave / Give",
            category = "Verbs",
            pronunciationNote = "Tees",
            exampleSentenceRoman = "Ó kane kitáb tis.",
            exampleSentenceArabic = "او کنے کتاب تِس۔",
            exampleSentenceEnglish = "He gave me a book.",
            linguisticNote = "Dravidian *tā / *tī (Tamil 'tā')."
        ),

        // Home & Daily Objects
        BrahuiWord(
            id = "w_ura",
            roman = "Urá",
            arabic = "اُرا",
            english = "House / Home",
            category = "Home",
            pronunciationNote = "Oo-raa",
            exampleSentenceRoman = "Kanna urá mash-ná kish-aṭí e.",
            exampleSentenceArabic = "کنا اُرا مش نا کشٹی ہے۔",
            exampleSentenceEnglish = "My house is beside the mountain."
        ),
        BrahuiWord(
            id = "w_kitab",
            roman = "Kitáb",
            arabic = "کتاب",
            english = "Book",
            category = "Home",
            pronunciationNote = "Kee-taab",
            exampleSentenceRoman = "Dád Brahui kitáb e.",
            exampleSentenceArabic = "داد براہوئی کتاب ہے۔",
            exampleSentenceEnglish = "This is a Brahui book."
        ),
        BrahuiWord(
            id = "w_pol",
            roman = "Pól",
            arabic = "پول",
            english = "Traditional cap (Balochi Topi)",
            category = "Home",
            pronunciationNote = "Pohl",
            exampleSentenceRoman = "Brahui pól báz sharrang e.",
            exampleSentenceArabic = "براہوئی پول باز شرنگ ہے۔",
            exampleSentenceEnglish = "The Brahui cap is very beautiful."
        ),

        // Time & Calendar
        BrahuiWord(
            id = "w_aino",
            roman = "Aino",
            arabic = "اینو",
            english = "Today",
            category = "Time",
            pronunciationNote = "Aye-noh",
            exampleSentenceRoman = "Aino de garma e.",
            exampleSentenceArabic = "اینو دے گرما ہے۔",
            exampleSentenceEnglish = "Today the day is warm."
        ),
        BrahuiWord(
            id = "w_pega",
            roman = "Pega",
            arabic = "پیگاہ",
            english = "Tomorrow / Morning",
            category = "Time",
            pronunciationNote = "Pay-gah",
            exampleSentenceRoman = "Pega nan bar-on.",
            exampleSentenceArabic = "پیگاہ نن بارون۔",
            exampleSentenceEnglish = "Tomorrow we will come."
        ),
        BrahuiWord(
            id = "w_darang",
            roman = "Dárang",
            arabic = "دارنگ",
            english = "Yesterday",
            category = "Time",
            pronunciationNote = "Daa-ruhng",
            exampleSentenceRoman = "Dárang pír bass.",
            exampleSentenceArabic = "دارنگ پیر بس۔",
            exampleSentenceEnglish = "Yesterday the rain came."
        )
    )

    val lessonUnits: List<LessonUnit> = BrahuiLessonsData.allLessons

    val grammarTopics: List<GrammarTopic> = BrahuiGrammarData.allGrammarTopics
}
