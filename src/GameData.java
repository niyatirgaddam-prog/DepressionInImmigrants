public class GameData {
    public static class Profile {
        final String name;
        final int age;
        final String origin;
        final String background;
        final String introduction;
        final boolean firstGeneration;
        final Scenario[] scenarios;

        Profile(String name, int age, String origin, String background, String introduction,
                boolean firstGeneration, Scenario[] scenarios) {
            this.name = name;
            this.age = age;
            this.origin = origin;
            this.background = background;
            this.introduction = introduction;
            this.firstGeneration = firstGeneration;
            this.scenarios = scenarios;
        }
    }

    public static class Scenario {
        final String title;
        final String setting;
        final String narration;
        final String thought;
        final String riskQuestion;
        final String[] riskChoices;
        final int riskCorrect;
        final String riskFeedback;
        final String protectionQuestion;
        final String[] protectionChoices;
        final int protectionCorrect;
        final String protectionFeedback;

        Scenario(String title, String setting, String narration, String thought,
                 String riskQuestion, String[] riskChoices, int riskCorrect, String riskFeedback,
                 String protectionQuestion, String[] protectionChoices, int protectionCorrect, String protectionFeedback) {
            this.title = title;
            this.setting = setting;
            this.narration = narration;
            this.thought = thought;
            this.riskQuestion = riskQuestion;
            this.riskChoices = riskChoices;
            this.riskCorrect = riskCorrect;
            this.riskFeedback = riskFeedback;
            this.protectionQuestion = protectionQuestion;
            this.protectionChoices = protectionChoices;
            this.protectionCorrect = protectionCorrect;
            this.protectionFeedback = protectionFeedback;
        }
    }

    private static final Scenario[] FIRST_SCENARIOS = {
        new Scenario("A Quiet Apartment", "home interior",
                "Marisol finishes dinner after a video call with her mother in Guatemala. Her old friend group has stopped sending frequent messages, and she has eaten alone most evenings this week.",
                "I am here, but I still feel far away from everyone who knows me.",
                "Which risk factor is most clearly present?",
                new String[]{"Social isolation after separation from close relationships", "A preference for quiet evenings by itself"}, 0,
                "Social isolation can increase depression risk. It is not simply being alone; prolonged disconnection from supportive relationships can make stress harder to carry.",
                "What would be the most helpful next step?",
                new String[]{"Join a local community group or schedule regular contact with a trusted person", "Ask a friend to visit while avoiding discussion of how isolated she feels"}, 0,
                "Regular contact and belonging strengthen protective support. A community connection does not need to replace family, and it should feel culturally comfortable and safe."),

        new Scenario("The Morning Meeting", "workplace meeting",
                "At work, Marisol understands the topic but needs extra time to find the right English phrase. A coworker sighs and says, “It would be easier if you just let someone else explain.”",
                "My English is improving. Needing a moment should not erase everything I know.",
                "What is the strongest risk factor in this situation?",
                new String[]{"Language barriers combined with social pressure or humiliation", "A temporary lack of confidence while learning unfamiliar vocabulary"}, 0,
                "Language-related stress is a risk factor when it contributes to exclusion, repeated embarrassment, or reduced workplace participation. Speaking more than one language is not a deficit.",
                "Which response is most protective?",
                new String[]{"Ask for clear written instructions and practical language support", "Memorize every phrase perfectly before requesting accommodations"}, 0,
                "Reasonable communication access and clear expectations can reduce strain while respecting Marisol's skill and dignity."),

        new Scenario("The Application Pile", "workplace office",
                "Marisol has applied for a position in her field. Employers repeatedly ask for a new local credential and offer only lower-paid work despite her years of experience.",
                "I am qualified, but it feels like my experience disappeared at the border.",
                "Which risk factor most directly describes this stress?",
                new String[]{"Financial instability and professional underemployment", "Career uncertainty after considering several types of work"}, 0,
                "Employment loss and prolonged financial uncertainty can increase stress and depression risk. Credential recognition barriers are a structural challenge, not a measure of personal ability.",
                "What response offers the strongest immediate support?",
                new String[]{"Create a plan with a career counselor and legal/credential resources while seeking stable income", "Apply only for roles matching her previous title and delay any income plan"}, 0,
                "A combination of practical financial planning, career guidance, and credential information addresses the situation rather than relying on individual willpower alone."),

        new Scenario("The Community Counter", "community office",
                "A staff member imitates Marisol's accent while repeating her request. When she objects, another person says, “Don't take it personally. We're all just joking.”",
                "It is one comment, but it makes me question whether I belong here.",
                "What is the key risk factor?",
                new String[]{"Repeated discrimination or humiliation based on identity", "Discomfort while navigating an unfamiliar service counter"}, 0,
                "Discrimination can increase vulnerability to distress and social withdrawal. It is not Marisol's sensitivity that creates the harm; the disrespectful behavior is the issue.",
                "Which response is most appropriate?",
                new String[]{"Document the incident and report it through a trusted workplace or community process", "Post publicly about the incident before gathering details or using formal support"}, 0,
                "Using a clear reporting process protects Marisol's dignity and can improve access. She should have support and should not have to endure repeated mistreatment."),

        new Scenario("The Search Bar", "community health clinic",
                "Marisol wakes tired and irritable. She looks online for mental health help but is unsure whether the clinic, insurance, or a counselor would understand her situation.",
                "I need help, but I do not know where to start.",
                "What risk factor is shown here?",
                new String[]{"Limited access and uncertainty about culturally responsive mental health care", "Feeling uncertain during an online search for health information"}, 0,
                "Barriers to mental health access can delay care and intensify distress. A confusing system should not be mistaken for lack of need or lack of resilience.",
                "Which action is most protective?",
                new String[]{"Contact a community health center or licensed provider and ask about language access and cost", "Continue researching providers until every question has a perfect answer before acting"}, 0,
                "Community clinics and licensed providers can explain options, language support, insurance, and treatment choices. Professional care is a valid resource, not a last resort."),

        new Scenario("The Holiday Invitation", "neighborhood community center",
                "At a neighborhood event, Marisol is unsure when to arrive, whether to bring food, or how to respond to unfamiliar jokes and greetings. The uncertainty makes her consider leaving early.",
                "I am trying to be polite, but every new custom feels like a test.",
                "Which risk factor fits this scenario?",
                new String[]{"Adjustment stress from unfamiliar cultural expectations", "Enjoying or disliking a particular holiday"}, 0,
                "Culture shock and adjustment stress can increase anxiety or withdrawal. Cultural preferences vary, and difficulty adapting to a new setting does not mean someone is ungrateful or unable to belong.",
                "What response provides appropriate support?",
                new String[]{"Ask a trusted participant or cultural liaison to explain local norms and attend at her own pace", "Attend the event without asking about customs and leave if uncertainty feels uncomfortable"}, 0,
                "Asking for guidance reduces uncertainty and makes participation safer. Gradual connection gives Marisol control while expanding support."),

        new Scenario("Sunday on the Phone", "family video call at home",
                "Marisol sits alone with her laptop open to a two-person video call. Across the screen, her sister from Guatemala looks tired and avoids discussing the house repairs. They both say they are fine, but Marisol cannot easily show comfort from thousands of miles away.",
                "Love is still there. Distance makes everything harder to explain.",
                "What is the main risk factor?",
                new String[]{"Family separation and limited communication with close family", "Using video calls to stay connected"}, 0,
                "Family separation can contribute to grief, loneliness, and stress. These feelings are understandable, even when the move is necessary or chosen.",
                "Which action is most protective?",
                new String[]{"Schedule dependable check-ins and create space for honest feelings with family or a counselor", "Hide all difficult emotions and minimize contact"}, 0,
                "Consistent, emotionally honest connection can reduce isolation. Counseling can also help Marisol process separation, guilt, or unresolved family concerns."),

        new Scenario("The Empty Community Table", "community center",
                "Marisol enters a Guatemala-themed community gathering at a neighborhood cultural center. The room is filled with families sharing familiar music, food, and greetings, but Marisol recently moved from Guatemala and has not met anyone here. She leaves before introductions become meaningful and wonders whether her experience will fit.",
                "Maybe belonging only happens for people who start here.",
                "Which risk factor is most relevant?",
                new String[]{"Community disconnection and lack of meaningful belonging", "A preference for having free time"}, 0,
                "A weak sense of community or cultural belonging can increase isolation. Belonging is built through repeated, respectful connection, not instant agreement or similarity.",
                "What is the best protective response?",
                new String[]{"Find an immigrant community or peer group that matches a manageable level of connection", "Assume no person or group could understand her and withdraw"}, 0,
                "Peer support and culturally familiar community spaces can strengthen connection. Marisol should be able to choose spaces where she feels respected and understood."),

        new Scenario("Caregiving After a Late Shift", "home kitchen",
                "After work, Marisol finds a stack of unpaid bills, a school form to translate, groceries to buy, and messages asking about her sister's children. She has also promised to send money to Guatemala. A half-written to-do list and three missed reminders make the list feel endless.",
                "If I stop for even a moment, who handles everything?",
                "What risk factor is present?",
                new String[]{"Long-term caregiving and financial responsibility with little recovery time", "Being willing to help family members"}, 0,
                "Cumulative responsibility can become chronic stress. Caregiving and supporting family are meaningful, but sustained overload can affect health and mood.",
                "Which response would best protect her well-being?",
                new String[]{"Set realistic limits and share tasks using family, community, or paid support resources", "Take responsibility for every need regardless of cost to her health"}, 0,
                "Sharing care and setting limits are protective. Support resources can help sustain Marisol's ability to help others rather than treating exhaustion as inevitable."),

        new Scenario("Words She Has Not Said", "counseling clinic waiting room",
                "Marisol grew up where people were told to be strong and keep private struggles private. She has difficulty saying she feels hopeless and wonders whether counseling would be judged.",
                "If I say it out loud, it becomes a burden to everyone.",
                "What risk factor is most strongly demonstrated?",
                new String[]{"Mental health stigma and reluctance to seek professional support", "Taking private time seriously"}, 0,
                "Stigma can delay recognition and care. Depression is a health condition involving mood and functioning, not weakness or a failure to be strong.",
                "Which next step is most protective?",
                new String[]{"Speak confidentially with a licensed counselor and ask a trusted person to help with the first step", "Keep everything private and wait for the feeling to disappear"}, 0,
                "Confidential professional care gives Marisol a safe place to discuss symptoms and options. Trusted support can reduce stigma and practical barriers without replacing clinical care.")
    };

    private static final Scenario[] SECOND_SCENARIOS = {
        new Scenario("Two Tables", "family dining room",
                "During Chuseok preparations, Minseo helps arrange songpyeon, prepare the ancestral memorial table, and join a family video call. Some classmates dismiss the Korean holiday as “just another dinner” and pressure Minseo to act as though it is unimportant.",
                "I like both worlds. Why do they make me choose one?",
                "Which risk factor is most clearly present?",
                new String[]{"Identity conflict created by competing cultural expectations", "Feeling hesitant before sharing a family tradition with classmates"}, 0,
                "Identity conflict can add stress when a person feels forced to reject or hide an important part of themselves. Enjoying more than one culture is not inherently harmful.",
                "What is the strongest protective response?",
                new String[]{"Explore identity with a trusted adult or peer and set boundaries about respect", "Completely hide one part of identity from everyone"}, 0,
                "Supportive relationships and respectful boundaries help integrate identity. Minseo does not need to choose a single culture to be accepted."),

        new Scenario("The Career Conversation", "home kitchen",
                "At the kitchen table, Minseo's parents point to their family's sacrifices and insist that medicine or law is the only secure future. One parent compares Minseo's interest in visual design with the paths they consider practical. Minseo feels loved but pressured to choose quickly.",
                "Their hopes feel like rules, even if they did not mean them that way.",
                "Which risk factor is most relevant?",
                new String[]{"Persistent pressure to meet family expectations", "Receiving family advice while weighing several career options"}, 0,
                "High pressure can increase distress when a student has little room for their own interests or fears severe rejection. Family concern can coexist with harmful pressure.",
                "Which response is most protective?",
                new String[]{"Have a calm family conversation and include a school counselor or trusted adult", "Make an immediate choice that ignores both personal interests and family concerns"}, 0,
                "A mediated conversation can clarify values and reduce misunderstandings. Career decisions are important, and Minseo deserves a voice in their future."),

        new Scenario("Hallway Comment", "school hallway",
                "In the hallway, several students gather around a Korean American classmate and laugh after one tells Minseo to “go back to where you came from.” The comment stings even though Minseo was born in the United States and has never lived in Korea.",
                "I was born here. Why does it still feel like I am a visitor?",
                "What is the key risk factor?",
                new String[]{"Discrimination and exclusion based on perceived cultural background", "Feeling unexpectedly out of place in a mixed peer group"}, 0,
                "Discrimination can affect belonging and mental well-being regardless of where someone was born. The comment is not harmless joking; it communicates exclusion.",
                "What is the safest supportive response?",
                new String[]{"Tell a trusted teacher or counselor and identify school reporting and ally resources", "Avoid the student directly but continue without discussing the incident with school staff"}, 0,
                "Trusted staff and formal school supports can address the behavior and reduce repeated harm. Minseo should not have to manage discrimination alone."),

        new Scenario("The Heritage Event", "school event",
                "At a school heritage night, Minseo has to explain Chuseok and hanbok while realizing that they cannot remember every food or family custom. A classmate jokes that Minseo is “not really Korean” unless the details are perfect.",
                "I know pieces of it, but not the whole story.",
                "Which risk factor is demonstrated?",
                new String[]{"Cultural disconnection combined with fear of not belonging", "Having limited but growing knowledge of a family tradition"}, 0,
                "Feeling disconnected from culture can create identity strain, especially if peers judge authenticity. No one must know or perform every tradition perfectly.",
                "What is the most helpful response?",
                new String[]{"Ask a family member or community source to share traditions and connect without pressure to prove identity", "Pretend to know everything or reject the culture completely"}, 0,
                "Curiosity with trusted family or community members can build connection safely. Identity can grow over time and may include uncertainty."),

        new Scenario("The Unspoken Feeling", "home living room",
                "Minseo has been crying after school but rarely talks about emotions at home. Their family believes stress is handled privately and asks Minseo to stop dwelling on difficult feelings.",
                "I want them to understand, but I do not want to disappoint or worry them.",
                "What is the key risk factor?",
                new String[]{"Mental health stigma and lack of emotionally safe communication", "Occasionally wanting private time after a difficult school day"}, 0,
                "Stigma and emotional silence can delay support. Depression involves persistent distress or impaired functioning and deserves care, not dismissal.",
                "Which action is most protective?",
                new String[]{"Choose a calm time to explain specific symptoms and request family or professional support", "Wait for the family to initiate a discussion and avoid describing the symptoms directly"}, 0,
                "Clear, specific communication can make family concerns easier to understand. A counselor can help Minseo and family discuss mental health in a respectful way."),

        new Scenario("The Comparison App", "school library",
                "Minseo opens an app filled with classmates' grades, contest wins, and college plans. The results arrive while Minseo is also finishing chores and meeting an application deadline. Every new post makes the remaining workload feel heavier.",
                "There is always one more thing I should be doing better.",
                "What risk factor is most strongly shown?",
                new String[]{"Constant academic pressure and harmful comparison", "Being motivated to improve after seeing others succeed"}, 0,
                "Sustained pressure and perfectionistic comparison can contribute to anxiety and depression risk. Achievement is not a reliable measure of personal worth.",
                "What is the most protective response?",
                new String[]{"Reduce comparison, prioritize sleep and recovery, and seek support from a counselor or trusted adult", "Set a strict study goal and cut sleep temporarily to meet the next deadline"}, 0,
                "Rest, realistic goals, and support protect health and can improve sustainable learning. A counselor can help Minseo address perfectionism or distress safely."),

        new Scenario("The Benefit Appointment", "family dining room",
                "Minseo translates a benefits form for their parent, explains documents, and answers unknown questions. It is late, homework is unfinished, and another appointment is scheduled tomorrow.",
                "Being needed matters, but I feel responsible for everything in our family.",
                "Which risk factor is most relevant?",
                new String[]{"Family role strain from repeated interpretation and system navigation", "Occasional language support for a parent during an appointment"}, 0,
                "Child or adolescent role strain can become chronic stress when responsibilities interfere with school, safety, sleep, or emotional support. Helping occasionally is not automatically harmful.",
                "What would provide the best protection?",
                new String[]{"Request qualified interpreter or community assistance and set limits on role responsibilities", "Help with simple tasks but ask the parent to manage the same appointment alone"}, 0,
                "Professional interpreters protect accuracy and reduce pressure on Minseo. Shared responsibility is a healthier family support structure."),

        new Scenario("The Group Chat", "school hallway",
                "On Minseo's phone, classmates share screenshots and sarcastic comments about Chuseok and Korean traditions. The group chat fills with laughing reactions. Minseo laughs along because speaking honestly might make the group turn the jokes toward them.",
                "If I explain, they might make it even worse.",
                "Which risk factor is demonstrated?",
                new String[]{"Social pressure to conceal cultural identity to gain acceptance", "Choosing which personal details to share in a new friendship"}, 0,
                "Hiding identity to avoid rejection can increase loneliness and reinforce belonging as conditional. Respectful friendships allow someone to express parts of themselves.",
                "Which response is most protective?",
                new String[]{"Use a clear boundary with the group and seek peers or adults who respect cultural identity", "Limit conversation with classmates until the conflict disappears naturally"}, 0,
                "Boundaries and affirming peer or adult support reduce isolation. A supportive response can be calm and direct rather than confrontational."),

        new Scenario("A Parent's Question", "home kitchen",
                "At the kitchen table, Minseo tells a parent that classmates judge their culture and identity. The parent responds with advice from their own immigrant experience: “At least you are safe and have opportunities.” Minseo hears the reassurance, but also feels unheard.",
                "I know they mean well. I still feel unheard.",
                "What is the key risk factor?",
                new String[]{"Intergenerational misunderstanding and invalidation of emotional experience", "Communicating differently because family members grew up with different pressures"}, 0,
                "Repeated dismissal can weaken communication and support, but these misunderstandings can often be addressed. Validating pain does not require agreeing with every interpretation.",
                "What is the most protective response?",
                new String[]{"Use specific examples, acknowledge shared goals, and seek a family or school mediator if needed", "Share only general information and keep the emotional details private"}, 0,
                "Specific, respectful communication reduces assumptions and preserves connection. Mediation can help family members hear one another while recognizing different contexts."),

        new Scenario("The Student Form", "school counselor office",
                "Inside a private school counseling office, Minseo sits across from a counselor who asks who in their life can provide support. Minseo realizes that no one at home discusses emotions easily, and they are often expected to solve problems alone.",
                "I do not want to be dramatic. I just need someone to understand.",
                "Which risk factor is most relevant?",
                new String[]{"A lack of reliable emotional support and limited opportunities to express distress", "Needing time to decide which trusted person would be most helpful"}, 0,
                "Insufficient emotional support can increase vulnerability during stress. It is appropriate to build a broader support network across trusted family, school, peers, or professionals.",
                "Which action is most protective?",
                new String[]{"Meet with the counselor, identify trusted support people, and discuss whether professional care could help", "Wait until the distress becomes severe enough to require immediate help"}, 0,
                "Counseling and a network of trusted supports can provide consistency and safety. Professional support is especially useful when stress persists or affects daily life.")
    };

    public static final Profile FIRST_PROFILE = new Profile(
            "Marisol Alvarez", 32,
            "Born in Guatemala · Personally immigrated to the United States",
            "Marisol moved to the United States six years ago to join her sister and find steadier work. She is an experienced medical-office coordinator who has been retraining in English while navigating unfamiliar services and schedules.",
            "Marisol has rebuilt much of her life across a long distance, but recent days have felt heavier. Work, family worries, and quiet evenings leave little room for herself. Each situation asks you to notice what is adding strain and what could offer real support.",
            true, FIRST_SCENARIOS);

    public static final Profile SECOND_PROFILE = new Profile(
            "Minseo Park", 17,
            "Born in the United States · Parents immigrated from South Korea",
            "Minseo grew up in California in a Korean American family that observes Chuseok, cooks from shared recipes, and sometimes uses formal Korean speech at home. They are thoughtful and independent, but often feel responsible for translating and explaining family needs.",
            "Minseo is entering a stressful senior year at school and feels pulled between Korean family customs, American peer culture, and expectations for academic success. Their story explores identity, family responsibility, discrimination, and support without implying that every Korean American experience is the same.",
            false, SECOND_SCENARIOS);
}
