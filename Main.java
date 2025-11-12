/** Main method: Sets up initial learning content for the mental health module
*Create a list of PageContent with text, image, and audio for the learning module.
*Creator： Yap Sin Er
*Tester： Chemmyline
*/
import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        List<PageContent> pages = new ArrayList<>();
        //pagenumber , page title , sub title , text 1(bold) , text 2(italice), image , audio
        pages.add(new PageContent("1", 
        "What is Mental Health?",
        "Welcome to Mental Health Awareness \n\n Definition(WHO):",
        "\"Mental health is a state of mental well-being that enables people to cope with the stresses of life, realize their abilities, learn well and work well, and contribute to their community.\"", 
        "It’s a basic human right—just as vital as physical health", 
        "Resources/thinking.png", 
        "SONG.wav" 
        ));

        pages.add(new PageContent("2", 
        "Emotional well-being",
        "Emotional well-being",
        "\"Emotional well-being involves not only managing difficulties, but also nurturing joy, self-awareness, and empathy.\"", 
        "Mental health, as the cornerstone of this process, makes emotional well-being possible.", 
        "Resources/emotional.png", 
        null
        ));

        pages.add(new PageContent("3", 
        "Challenges",
        "Common Mental Health Challenges",
        "\"1 in 8 people will experience mental health challenges. Feeling anxious, depressed, lonely, or unsure at times doesn’t mean you’re broken—it means you’re human.\"", 
        "Awareness is the first step toward healing.", 
        "Resources/firststep.png", 
        null
        ));
        
        pages.add(new PageContent("4", 
        "Techiniques",
        "Stress Management Techniques",
        "\"Stress is inevitable—but how you respond to it makes all the difference.\"", 
        "• Pause & Breathe ：\nEven 30 seconds of deep breathing can reset your stress response\n\n• Move Your Body ：\nA short walk or stretching breaks tension cycles\n\n• Schedule Worry Time ：\nContain anxious thoughts by setting aside 10 minutes daily to process them", 
        "Resources/move.png", 
        null
        ));
        
        pages.add(new PageContent("5", 
        "Changing",
        "Reframing Negative Thoughts",
        "Your thoughts shape your reality—but you can reshape your thoughts.", 
        "Try This:\n\n• Spot the Pattern ：\nNotice Phrases like \"I always fail\" or \"This will never work.\"\n\n• Challenge the Evidence ：\nAsk:\"Is this 100% true?What's a counterexample?\"\n\n• Rewrite the Script ：\nReplace\"I cant handle this\" with \" I've handled hard things before.\"", 
        "Resources/mindset.png", 
        null
        ));

        pages.add(new PageContent("6", 
        "Lifestyle",
        "How a Healthy Lifestyle Supports Mental Health",
        "\"Your mind and body aren’t separate—they’re partners.\"", 
        "Science-Backed Connections:\n\n• Sleep :\nPoor sleep heightens anxiety. Aim for 7–9 hours.\n\n• Nutrition : \nOmega-3s (fish, nuts) and probiotics (yogurt) boost mood.\n\n• Movement :\n20 mins of walking daily lowers stress hormones." ,
        "Resources/lifestyle.png", 
        null
        ));

        pages.add(new PageContent("7", 
        "Built Cultivate Support",
        "Building a Support System\n\nNo one heals alone—we’re wired for connection.",
        "\"Always remember that Asking for help isn’t a burden—it’s how humans evolved to survive.\"", 
        "How to Cultivate Support:\n\n• Be Specific When Asking for Help ： \nInstead of \"I’m stressed,\" try \"Can we talk? I’d love your advice.\"\n\n• Diversify Your Circle : \nFriends, family, support groups, or therapists offer different strengths.\n\n• Give to Receive : \nListening to others often strengthens your own support network.", 
        "Resources/encouragement.png", 
        null
        ));

        pages.add(new PageContent("8", 
        "Myths",
        "Breaking Common Mental Health Myths",
        "\"Misinformation silences people. Sharing facts saves lives.\"", 
        "Myth 1: \"Mental health struggles mean you’re weak.\"\nFact: Mental health challenges are not a character flaw—they’re a human experience. Strength is asking for help.\n\nMyth 2: \"Therapy is only for ‘serious’ problems.\"\nFact: Therapy is like a mental fitness gym—useful for growth, not just crises.\n\nMyth 3: \"You can just ‘snap out of it.’\"\nFact: You wouldn’t tell someone with a broken leg to \"walk it off.\" Healing takes time and tools.", 
        "Resources/myth.png", 
        null
        ));

        pages.add(new PageContent("9", 
        "WHEN",
        "When to Seek Help",
        "Recognizing the Right Time to Reach Out", 
        "You Might Need Support If:\n\n• Feel persistently sad/angry for 2+ weeks\n• Lose interest in activities you once enjoyed\n• Experience sleep/appetite changes\n• See declining work/school performance\n• Receive multiple concerns from others", 
        "Resources/when.png", 
        null
        ));

        pages.add(new PageContent("10", 
        "Action",
        "Encouragement & Action Plan",
        "\"You’re Not Alone—Where to Find Support.\"", 
        "Malaysian-Friendly Options:\n\n Immediate Relief:\n• Befrienders KL (03-7627 2929)-multilingual\n• Talian Kasih (15999) - Family-focused support\n\n Next-Level Care:\n• Government hospital psychiatric departments\n• Private options like Mindy app starting from RM50/session", 
        "Resources/encouragement.png", 
        "SONG.wav" 
        ));

        LearningModule module = new LearningModule(
            "Mental Health Awareness",
            "Yap Sin Er",
            "This module teaches you about mental health.",
            pages
        );


        javax.swing.SwingUtilities.invokeLater(() -> {
            new MainPageGUI(module);
        });
    }
}
