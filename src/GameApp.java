import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.geom.RoundRectangle2D;
import java.awt.geom.Path2D;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameApp extends JFrame {
    static final Color NAVY = new Color(25, 52, 78);
    static final Color TEAL = new Color(45, 126, 128);
    static final Color SAGE = new Color(132, 166, 150);
    static final Color CREAM = new Color(248, 247, 242);
    static final Color INK = new Color(38, 55, 65);

    private final Map<String, BufferedImage> imageCache = new ConcurrentHashMap<>();
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);
    private GameData.Profile profile;
    private int scenarioIndex;
    private int score;

    public GameApp() {
        super("Between Worlds: An Immigrant Stories Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1120, 760);
        setMinimumSize(new Dimension(900, 650));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        preloadAssets();
        root.setBackground(CREAM);
        root.add(welcomeScreen(), "welcome");
        root.add(selectionScreen(), "selection");
        setContentPane(root);
        cards.show(root, "welcome");
    }

    private JPanel welcomeScreen() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(NAVY); g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(45, 126, 128, 120)); g2.fillOval(-220, getHeight() - 380, 650, 650);
                g2.setColor(new Color(132, 166, 150, 100)); g2.fillOval(getWidth() - 470, -220, 650, 650);
                g2.dispose();
            }
        };
        JPanel copy = column(70, 90, 50, 90);
        copy.add(label("HOSA HEALTH AWARENESS GAME", 13, true, new Color(206, 226, 229)));
        copy.add(Box.createVerticalStrut(18));
        copy.add(label("Between Worlds", 52, true, Color.WHITE));
        copy.add(label("Immigrant Stories", 28, false, new Color(205, 225, 217)));
        copy.add(Box.createVerticalStrut(28));
        copy.add(text("Explore everyday experiences that can affect mental well-being in immigrant communities. Recognize risk factors, choose supportive responses, and learn how connection and professional support can help.", 17, Color.WHITE, 560));
        copy.add(Box.createVerticalStrut(34));
        JButton start = button("Begin the Stories", CREAM, NAVY, 18);
        start.addActionListener(e -> cards.show(root, "selection"));
        copy.add(start);
        panel.add(copy, BorderLayout.WEST);

        JPanel art = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g); drawWelcomePortrait(g, getWidth(), getHeight());
            }
        };
        art.setOpaque(false); art.setPreferredSize(new Dimension(390, 760));
        panel.add(art, BorderLayout.EAST);
        return panel;
    }

    private JPanel selectionScreen() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CREAM);
        JPanel header = column(28, 48, 8, 48);
        header.add(label("Choose a Story", 34, true, NAVY));
        header.add(Box.createVerticalStrut(8));
        header.add(text("Neither experience defines every immigrant person. Each profile explores possible challenges while leaving room for individual differences.", 14, INK, 760));
        panel.add(header, BorderLayout.NORTH);
        JPanel profiles = new JPanel(new GridLayout(1, 2, 24, 0));
        profiles.setOpaque(false); profiles.setBorder(new EmptyBorder(10, 48, 48, 48));
        profiles.add(profileCard(GameData.FIRST_PROFILE));
        profiles.add(profileCard(GameData.SECOND_PROFILE));
        panel.add(profiles, BorderLayout.CENTER);
        return panel;
    }

    private JPanel profileCard(GameData.Profile p) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(210, 220, 217)), new EmptyBorder(18, 18, 18, 18)));
        JPanel portrait = new JPanel() {
            @Override protected void paintComponent(Graphics g) { super.paintComponent(g); drawPortrait(g, getWidth(), getHeight(), p); }
        };
        portrait.setOpaque(false); portrait.setPreferredSize(new Dimension(220, 210));
        card.add(portrait, BorderLayout.NORTH);
        JPanel details = column(12, 6, 0, 6);
        details.add(label(p.name + "  ·  " + p.age, 22, true, NAVY));
        details.add(Box.createVerticalStrut(5));
        details.add(label(p.origin, 13, true, TEAL));
        details.add(Box.createVerticalStrut(10));
        details.add(text(p.background, 14, INK, 420));
        details.add(Box.createVerticalStrut(12));
        JButton select = button("Enter " + p.name.split(" ")[0] + "'s Story", TEAL, Color.WHITE, 15);
        select.addActionListener(e -> startStory(p));
        details.add(select);
        card.add(details, BorderLayout.CENTER);
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(TEAL, 2, true), new EmptyBorder(17, 17, 17, 17)));
            }
            @Override public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(210, 220, 217)), new EmptyBorder(18, 18, 18, 18)));
            }
        });
        return card;
    }

    private void startStory(GameData.Profile p) {
        profile = p; scenarioIndex = 0; score = 0;
        JPanel intro = introductionScreen(p);
        root.add(intro, "intro"); cards.show(root, "intro");
    }

    private JPanel introductionScreen(GameData.Profile p) {
        JPanel panel = new JPanel(new BorderLayout()); panel.setBackground(CREAM);
        JPanel portrait = new JPanel() {
            @Override protected void paintComponent(Graphics g) { super.paintComponent(g); drawPortrait(g, getWidth(), getHeight(), p); }
        };
        portrait.setPreferredSize(new Dimension(460, 760)); panel.add(portrait, BorderLayout.WEST);
        JPanel copy = column(70, 70, 50, 70);
        copy.add(label("STORY INTRODUCTION", 12, true, TEAL));
        copy.add(Box.createVerticalStrut(16));
        copy.add(label("Meet " + p.name, 38, true, NAVY));
        copy.add(Box.createVerticalStrut(24));
        copy.add(text(p.introduction, 17, INK, 500));
        copy.add(Box.createVerticalStrut(30));
        JButton start = button("Begin Scenario 1", TEAL, Color.WHITE, 16);
        start.addActionListener(e -> showScenario());
        copy.add(start); panel.add(copy, BorderLayout.CENTER);
        return panel;
    }

    private void showScenario() {
        GameData.Scenario s = profile.scenarios[scenarioIndex];
        JLayeredPane screen = scenarioScreen(s);
        String name = "scenario-" + scenarioIndex;
        root.add(screen, name); cards.show(root, name);
    }

    private JLayeredPane scenarioScreen(GameData.Scenario s) {
        JLayeredPane panel = new JLayeredPane();
        panel.setBackground(NAVY);

        JPanel scene = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawSetting(g, getWidth(), getHeight(), s.title, s.setting, profile);
            }
        };
        scene.setBounds(0, 0, 1120, 760);
        panel.add(scene, JLayeredPane.DEFAULT_LAYER);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(true);
        topBar.setBackground(new Color(10, 18, 28, 150));
        topBar.setBounds(0, 0, 1120, 42);
        JLabel sceneTitle = label(s.title, 12, true, new Color(238, 244, 242));
        sceneTitle.setBorder(new EmptyBorder(0, 18, 0, 18));
        topBar.add(sceneTitle, BorderLayout.WEST);
        JLabel progressText = label((scenarioIndex + 1) + " / " + profile.scenarios.length, 11, true, new Color(213, 222, 218));
        progressText.setBorder(new EmptyBorder(0, 18, 0, 18));
        topBar.add(progressText, BorderLayout.EAST);
        panel.add(topBar, JLayeredPane.PALETTE_LAYER);

        JPanel circularPortrait = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawCircularPortrait(g, getWidth(), getHeight(), profile);
            }
        };
        circularPortrait.setOpaque(false);
        boolean portraitOnLeft = s.title.toLowerCase().contains("meeting")
                || s.title.toLowerCase().contains("application")
                || s.title.toLowerCase().contains("hallway")
                || s.title.toLowerCase().contains("library")
                || s.title.toLowerCase().contains("community counter");
        circularPortrait.setBounds(portraitOnLeft ? 70 : 890, 260, 200, 200);
        circularPortrait.setVisible(true);
        panel.add(circularPortrait, JLayeredPane.PALETTE_LAYER);

        JPanel narration = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth();
                int h = getHeight();

                for (int i = 0; i < 32; i++) {
                    float alpha = Math.min(1f, i / 31f);
                    g2.setComposite(AlphaComposite.SrcOver);
                    g2.setColor(new Color(12, 25, 38, (int)(220 * alpha)));
                    g2.fillRoundRect(i, i, w - i * 2, h - i * 2, Math.max(8, 24 - i / 3), Math.max(8, 24 - i / 3));
                }

                g2.dispose();
            }
        };
        narration.setOpaque(false);
        narration.setBorder(new EmptyBorder(22, 52, 22, 52));
        JTextArea narrationText = text(s.narration, 18, Color.WHITE, 760);
        narrationText.setMaximumSize(new Dimension(760, 180));
        narration.add(narrationText, BorderLayout.CENTER);
        narration.setBounds(80, 570, 960, 90);
        narration.setVisible(false);
        panel.add(narration, JLayeredPane.POPUP_LAYER);

        JPanel thought = bubble(s.thought, 470, portraitOnLeft);
        String lowerTitle = s.title.toLowerCase();
        boolean characterLeft = portraitOnLeft;
        int bubbleX = characterLeft ? 290 : 520;
        thought.setBounds(bubbleX, 280, thought.getPreferredSize().width, thought.getPreferredSize().height);
        thought.setVisible(false);
        panel.add(thought, JLayeredPane.POPUP_LAYER);

        JPanel interaction = new JPanel(new CardLayout());
        interaction.setOpaque(true);
        interaction.setBackground(new Color(38, 68, 84, 238));
        interaction.setBorder(new EmptyBorder(22, 34, 22, 34));
        interaction.setPreferredSize(new Dimension(760, 270));
        interaction.setMinimumSize(new Dimension(760, 270));

        JPanel interactionShell = new JPanel(new BorderLayout(12, 0));
        interactionShell.setOpaque(true);
        interactionShell.setBackground(new Color(38, 68, 84, 238));
        interactionShell.setBounds(70, 510, 980, 180);

        JScrollPane interactionScroll = new JScrollPane(interaction);
        interactionScroll.setBorder(null);
        interactionScroll.setOpaque(false);
        interactionScroll.getViewport().setOpaque(false);
        interactionScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        interactionScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        interactionScroll.getVerticalScrollBar().setUnitIncrement(18);
        interactionShell.add(interactionScroll, BorderLayout.CENTER);
        JPanel risk = questionPanel("01 · Identify the risk factor", s.riskQuestion, s.riskChoices,
                s.riskCorrect, s.riskFeedback, "Next: Protective Response", interaction, true);
        JPanel protection = questionPanel("02 · Choose the protective response", s.protectionQuestion, s.protectionChoices,
                s.protectionCorrect, s.protectionFeedback,
                scenarioIndex == profile.scenarios.length - 1 ? "View Results" : "Next Scenario", interaction, false);
        interaction.add(risk, "risk");
        interaction.add(protection, "protection");
        interaction.setVisible(false);
        interactionShell.setVisible(false);
        panel.add(interactionShell, JLayeredPane.POPUP_LAYER);

        JButton continueButton = button("Continue  ·  Enter", new Color(31, 54, 70, 235), Color.WHITE, 13);
        continueButton.setBounds(875, 700, 220, 48);
        continueButton.setVisible(true);
        panel.add(continueButton, JLayeredPane.MODAL_LAYER);

        panel.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override public void componentResized(java.awt.event.ComponentEvent e) {
                int width = panel.getWidth();
                int height = panel.getHeight();
                if (width <= 0 || height <= 0) return;
                scene.setBounds(0, 0, width, height);
                topBar.setBounds(0, 0, width, 42);
                int shellWidth = Math.min(1020, width - 100);
                int shellHeight = Math.max(220, height - 500);
                interactionShell.setBounds((width - shellWidth) / 2, height - shellHeight - 30, shellWidth, shellHeight);
                continueButton.setBounds(width - 240, height - 52, 220, 44);
                narration.setBounds((width - 960) / 2, height - 300, Math.min(960, width - 80), 90);
                circularPortrait.setBounds(portraitOnLeft ? 70 : width - 270, height - 510, 200, 200);
                thought.setBounds(portraitOnLeft ? 290 : width - 590, height - 520, thought.getPreferredSize().width, thought.getPreferredSize().height);
            }
        });

        final int[] stage = {0};
        Runnable advance = () -> {
            stage[0]++;
            if (stage[0] == 1) {
                narration.setVisible(true);
                narration.repaint();
            }
            if (stage[0] == 2) {
                thought.setVisible(true);
                thought.repaint();
            }
            if (stage[0] == 3) {
                narration.setVisible(false);
                thought.setVisible(false);
                circularPortrait.setVisible(false);
                continueButton.setVisible(false);
                interaction.setVisible(true);
                interactionShell.setVisible(true);
                interaction.revalidate();
                interaction.repaint();
            }
        };
        continueButton.addActionListener(e -> advance.run());
        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ENTER"), "continueScene");
        panel.getActionMap().put("continueScene", new AbstractAction() {
            @Override public void actionPerformed(java.awt.event.ActionEvent e) {
                if (stage[0] < 3) advance.run();
            }
        });
        return panel;
    }

    private JPanel questionPanel(String headingText, String question, String[] choices, int correct,
                                 String feedback, String nextText, JPanel interaction, boolean riskQuestion) {
        JPanel panel = new JPanel(new BorderLayout(18, 8)); panel.setOpaque(false);
        JPanel north = column(0, 0, 0, 0);
        north.add(label(headingText, 12, true, new Color(150, 205, 197))); north.add(Box.createVerticalStrut(8));
        north.add(text(question, 16, Color.WHITE, 860)); panel.add(north, BorderLayout.NORTH);
        JPanel choicesPanel = new JPanel(new GridLayout(1, choices.length, 14, 0)); choicesPanel.setOpaque(false); choicesPanel.setPreferredSize(new Dimension(700, 112));
        JPanel feedbackPanel = column(0, 0, 0, 0);
        JButton next = button(nextText, TEAL, Color.WHITE, 13);
        next.setMinimumSize(new Dimension(180, 52));
        next.setPreferredSize(new Dimension(220, 52));
        next.setVisible(false);

        String[] displayedChoices = choices.clone();
        int[] sourceIndexes = new int[choices.length];
        for (int i = 0; i < choices.length; i++) sourceIndexes[i] = i;
        if (choices.length == 2) {
            int cycle = scenarioIndex % 4;
            int correctPosition = riskQuestion
                    ? (cycle == 0 || cycle == 3 ? 0 : 1)
                    : (cycle == 1 || cycle == 2 ? 0 : 1);
            if (correctPosition != correct) {
                String temporaryChoice = displayedChoices[0];
                displayedChoices[0] = displayedChoices[1];
                displayedChoices[1] = temporaryChoice;
                int temporaryIndex = sourceIndexes[0];
                sourceIndexes[0] = sourceIndexes[1];
                sourceIndexes[1] = temporaryIndex;
            }
        }

        for (int i = 0; i < displayedChoices.length; i++) {
            final int answer = sourceIndexes[i];
            JButton choice = answerButton(displayedChoices[i]);
            choice.addActionListener(e -> {
                for (Component c : choicesPanel.getComponents()) {
                    if (c instanceof JButton button) {
                        button.setFocusable(false);
                        button.setCursor(Cursor.getDefaultCursor());
                    }
                }
                boolean right = answer == correct;
                choice.setOpaque(true);
                choice.setForeground(Color.WHITE);
                choice.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(right ? new Color(150, 210, 178) : new Color(234, 168, 150), 3),
                        new EmptyBorder(12,16,12,16)));
                choice.repaint();
                if (right) score++;
                feedbackPanel.removeAll();
                feedbackPanel.add(label(right ? "Correct" : "Consider this again", 13, true,
                        right ? new Color(150, 210, 178) : new Color(234, 168, 150)));
                feedbackPanel.add(Box.createVerticalStrut(4));
                feedbackPanel.add(label(feedback, 13, false, new Color(230, 236, 234)));
                feedbackPanel.add(Box.createVerticalStrut(8)); feedbackPanel.add(next);
                next.setVisible(true); feedbackPanel.revalidate(); feedbackPanel.repaint();
            });
            choicesPanel.add(choice);
        }
        JPanel center = new JPanel(new BorderLayout(12, 8)); center.setOpaque(false);
        center.add(choicesPanel, BorderLayout.NORTH); center.add(feedbackPanel, BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);
        next.addActionListener(e -> {
            CardLayout layout = (CardLayout) interaction.getLayout();
            if (riskQuestion) layout.show(interaction, "protection");
            else if (scenarioIndex == profile.scenarios.length - 1) {
                root.add(resultsScreen(), "results"); cards.show(root, "results");
            } else { scenarioIndex++; showScenario(); }
        });
        return panel;
    }

    private JPanel resultsScreen() {
        JPanel panel = new JPanel(new BorderLayout()); panel.setBackground(CREAM);
        JPanel copy = column(70, 100, 50, 100);
        copy.add(label("STORY COMPLETE", 12, true, TEAL)); copy.add(Box.createVerticalStrut(10));
        copy.add(label("Your Reflection", 38, true, NAVY)); copy.add(Box.createVerticalStrut(14));
        copy.add(label(score + " / " + (profile.scenarios.length * 2) + " answers correct", 24, true, TEAL));
        copy.add(Box.createVerticalStrut(20));
        copy.add(text("Risk factors can increase vulnerability to depression, but they do not cause depression by themselves. Protective factors such as trusted relationships, culturally responsive support, and professional care can reduce pressure and improve well-being. If distress lasts, feels overwhelming, or interferes with daily life, consider speaking with a licensed mental health professional or another trusted person.", 15, INK, 760));
        copy.add(Box.createVerticalStrut(24));
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0)); actions.setOpaque(false);
        JButton replay = button("Replay This Story", TEAL, Color.WHITE, 15);
        replay.addActionListener(e -> startStory(profile));
        JButton choose = button("Choose Another Character", CREAM, NAVY, 15);
        choose.addActionListener(e -> cards.show(root, "selection"));
        actions.add(replay); actions.add(choose); copy.add(actions); panel.add(copy, BorderLayout.CENTER);
        JPanel art = new JPanel() {
            @Override protected void paintComponent(Graphics g) { super.paintComponent(g); drawPortrait(g, getWidth(), getHeight(), profile); }
        };
        art.setPreferredSize(new Dimension(360, 760)); panel.add(art, BorderLayout.EAST);
        return panel;
    }

    private void preloadAssets() {
        String[] assets = {"marisol.jpg", "jordan.jpg",
                "personalized/01_empty_table.jpg", "personalized/02_office_meeting.jpg", "personalized/03_work_documents.jpg", "personalized/04_group_discussion.jpg", "personalized/05_laptop_search.jpg", "personalized/06_indoor_gathering.jpg", "personalized/07_video_call.jpg", "personalized/08_people_distributing_food.jpg", "personalized/09_financial_documents.jpg", "personalized/10_stressed_couch.jpg",
                "personalized/11_mother_daughter_food.jpg", "personalized/12_father_son.jpg", "personalized/13_bullying_classroom.jpg", "personalized/14_student_from_behind.jpg", "personalized/15_student_notebook.jpg", "personalized/16_planner_phone.jpg", "personalized/17_paperwork.jpg", "personalized/18_smartphone.jpg", "personalized/19_family_meal.jpg", "personalized/20_counselor_office.jpg"};
        for (String asset : assets) loadAsset(asset);
    }

    private void fadeIn(JComponent component) {
        component.setVisible(true);
        final int[] frame = {0};
        Timer fade = new Timer(25, null);
        fade.addActionListener(e -> {
            frame[0]++;
            component.repaint();
            if (frame[0] >= 8) ((Timer) e.getSource()).stop();
        });
        fade.start();
    }

    private JPanel bubble(String message, int preferredWidth, boolean portraitOnLeft) {
        int messageLength = message.length();
        int bubbleWidth = messageLength > 95 ? preferredWidth : messageLength > 70 ? 460 : messageLength > 45 ? 360 : 280;
        int bubbleHeight = messageLength > 95 ? 96 : messageLength > 70 ? 84 : 70;

        JPanel bubble = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                java.awt.geom.Path2D.Double shape = new java.awt.geom.Path2D.Double();
                shape.moveTo(42, 6);
                shape.curveTo(18, 6, 6, 18, 6, 34);
                shape.curveTo(6, 52, 18, 62, 42, 64);
                shape.curveTo(86, 68, 142, 66, 202, 66);
                shape.curveTo(262, 66, 318, 68, w - 42, 64);
                shape.curveTo(w - 18, 62, w - 6, 50, w - 6, 34);
                shape.curveTo(w - 6, 18, w - 18, 6, w - 42, 6);
                shape.curveTo(w - 112, 2, 112, 2, 42, 6);

                if (portraitOnLeft) {
                    shape.moveTo(38, 60);
                    shape.curveTo(30, 72, 18, 82, 5, 88);
                    shape.curveTo(24, 91, 44, 82, 52, 62);
                } else {
                    shape.moveTo(w - 38, 60);
                    shape.curveTo(w - 30, 72, w - 18, 82, w - 5, 88);
                    shape.curveTo(w - 24, 91, w - 44, 82, w - 52, 62);
                }
                shape.closePath();

                g2.setColor(new Color(230, 239, 241));
                g2.fill(shape);

                g2.setColor(new Color(95, 127, 137));
                g2.setStroke(new BasicStroke(2.2f));
                g2.draw(shape);

                g2.dispose();
            }
        };
        bubble.setOpaque(false);
        bubble.setBorder(new EmptyBorder(14, 24, 18, 24));
        bubble.setPreferredSize(new Dimension(bubbleWidth, bubbleHeight));

        JTextArea area = new JTextArea(message);
        area.setFont(getFontForUI(16, false));
        area.setForeground(new Color(25, 55, 68));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setOpaque(false);
        bubble.add(area, BorderLayout.CENTER);
        bubble.setSize(bubbleWidth, bubbleHeight);
        return bubble;
    }

    private JPanel column(int top, int left, int bottom, int right) {
        JPanel panel = new JPanel(); panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); panel.setBorder(new EmptyBorder(top, left, bottom, right));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT); return panel;
    }

    private JButton button(String text, Color bg, Color fg, int size) {
        JButton b = new JButton(text); b.setFont(getFontForUI(size, true));
        b.setForeground(fg); b.setBackground(bg); b.setOpaque(true); b.setBorder(new EmptyBorder(12,22,12,22));
        b.setFocusPainted(false); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setAlignmentX(Component.LEFT_ALIGNMENT); b.setMinimumSize(new Dimension(180,52)); b.setPreferredSize(new Dimension(220,52)); b.setMaximumSize(new Dimension(520,52));
        b.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(bg.darker(), 1), new EmptyBorder(11, 21, 11, 21))); }
            @Override public void mouseExited(MouseEvent e) { b.setBorder(new EmptyBorder(12, 22, 12, 22)); }
        });
        return b;
    }

    private Font getFontForUI(int size, boolean bold) {
        String[] families = {"Avenir Next", "Helvetica Neue", "Gill Sans", "Georgia"};
        for (String family : families) {
            Font font = new Font(family, bold ? Font.BOLD : Font.PLAIN, size);
            if (!"Dialog".equals(font.getFamily())) return font;
        }
        return new Font(Font.SANS_SERIF, bold ? Font.BOLD : Font.PLAIN, size);
    }

    private JButton answerButton(String text) {
        JButton b = new JButton("<html><body style='width:170px'>" + text + "</body></html>");
        b.setFont(getFontForUI(14, true)); b.setForeground(Color.WHITE); b.setBackground(new Color(42, 68, 82, 235)); b.setOpaque(true);
        b.setMinimumSize(new Dimension(300, 112));
        b.setPreferredSize(new Dimension(340, 112));
        b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(126, 153, 158, 180)), new EmptyBorder(12,16,12,16)));
        b.setFocusPainted(false); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); return b;
    }

    private JLabel label(String text, int size, boolean bold, Color color) {
        JLabel l = new JLabel(text); l.setFont(getFontForUI(size, bold));
        l.setForeground(color); l.setAlignmentX(Component.LEFT_ALIGNMENT); return l;
    }

    private JTextArea text(String text, int size, Color color, int width) {
        JTextArea area = new JTextArea(text); area.setFont(getFontForUI(size, false));
        area.setForeground(color); area.setLineWrap(true); area.setWrapStyleWord(true); area.setEditable(false);
        area.setOpaque(false); area.setAlignmentX(Component.LEFT_ALIGNMENT); area.setMaximumSize(new Dimension(width, 180)); return area;
    }

    private void drawPortrait(Graphics g, int w, int h, GameData.Profile p) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        BufferedImage portrait = loadAsset(p.firstGeneration ? "marisol.jpg" : "jordan.jpg");
        if (portrait != null) {
            drawImageCover(g2, portrait, 0, 0, w, h);
            g2.setColor(new Color(25, 52, 78, 55));
            g2.fillRect(0, 0, w, h);
            g2.dispose();
            return;
        }

        Paint background = new GradientPaint(0, 0, p.firstGeneration ? new Color(205, 226, 223) : new Color(207, 220, 229),
                w, h, p.firstGeneration ? new Color(245, 239, 220) : new Color(237, 239, 227));
        g2.setPaint(background); g2.fillRect(0, 0, w, h);

        g2.setColor(new Color(255, 255, 255, 120));
        g2.fill(new RoundRectangle2D.Float(w * 0.58f, h * 0.08f, w * 0.26f, h * 0.38f, 12, 12));
        g2.setColor(new Color(92, 135, 142, 150));
        g2.drawLine((int)(w * 0.71), (int)(h * 0.08), (int)(w * 0.71), (int)(h * 0.46));
        g2.drawLine((int)(w * 0.58), (int)(h * 0.27), (int)(w * 0.84), (int)(h * 0.27));

        int cx = w / 2;
        int faceY = h / 2 - 48;
        g2.setColor(p.firstGeneration ? new Color(54, 70, 82) : new Color(38, 45, 55));
        g2.fillOval(cx - 78, faceY - 48, 156, 128);
        g2.setColor(new Color(224, 178, 138));
        g2.fill(new java.awt.geom.Ellipse2D.Float(cx - 55, faceY - 20, 110, 126));

        if (p.firstGeneration) {
            g2.setColor(new Color(52, 58, 66));
            g2.fill(new java.awt.geom.Ellipse2D.Float(cx - 62, faceY - 35, 124, 58));
            g2.fillRoundRect(cx - 66, faceY - 10, 38, 78, 20, 20);
            g2.fillRoundRect(cx + 28, faceY - 10, 38, 78, 20, 20);
        } else {
            g2.setColor(new Color(35, 39, 48));
            g2.fill(new java.awt.geom.Ellipse2D.Float(cx - 64, faceY - 42, 128, 70));
            g2.fillRoundRect(cx - 65, faceY - 16, 32, 86, 16, 16);
            g2.fillRoundRect(cx + 33, faceY - 16, 32, 86, 16, 16);
        }

        g2.setColor(new Color(92, 65, 55));
        g2.fillOval(cx - 34, faceY + 20, 9, 7); g2.fillOval(cx + 25, faceY + 20, 9, 7);
        g2.setColor(new Color(70, 50, 44));
        g2.draw(new java.awt.geom.Arc2D.Float(cx - 19, faceY + 42, 38, 20, 195, 150, java.awt.geom.Arc2D.OPEN));

        g2.setColor(p.firstGeneration ? new Color(42, 86, 96) : new Color(69, 113, 126));
        g2.fillRoundRect(cx - 88, faceY + 82, 176, h - faceY - 44, 42, 42);
        g2.setColor(new Color(255, 255, 255, 65));
        g2.fillRoundRect(cx - 18, faceY + 86, 36, h - faceY - 64, 18, 18);

        g2.setColor(new Color(38, 55, 65, 150));
        g2.setStroke(new BasicStroke(2));
        g2.draw(new RoundRectangle2D.Float(10, 10, w - 20, h - 20, 18, 18));
        g2.dispose();
    }

    private void drawSceneCharacter(Graphics g, int w, int h, GameData.Profile p) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        BufferedImage portrait = loadAsset(p.firstGeneration ? "marisol.jpg" : "jordan.jpg");
        if (portrait != null) {
            g2.setClip(new RoundRectangle2D.Float(8, 8, w - 16, h - 16, 24, 24));
            drawImageCover(g2, portrait, 8, 8, w - 16, h - 16);
            g2.setClip(null);
            g2.setColor(new Color(255, 255, 255, 175));
            g2.setStroke(new BasicStroke(3));
            g2.draw(new RoundRectangle2D.Float(8, 8, w - 16, h - 16, 24, 24));
            g2.dispose();
            return;
        }
        int cx = w / 2;

        g2.setColor(new Color(50, 58, 68));
        g2.fillOval(cx - 48, 18, 96, 72);
        g2.setColor(new Color(224, 178, 138));
        g2.fillOval(cx - 42, 28, 84, 78);
        if (p.firstGeneration) {
            g2.setColor(new Color(48, 54, 62));
            g2.fillOval(cx - 50, 12, 100, 54);
            g2.fillRoundRect(cx - 52, 38, 24, 48, 12, 12);
            g2.fillRoundRect(cx + 28, 38, 24, 48, 12, 12);
        } else {
            g2.setColor(new Color(34, 39, 48));
            g2.fillOval(cx - 49, 8, 98, 58);
            g2.fillRoundRect(cx - 50, 32, 24, 44, 12, 12);
            g2.fillRoundRect(cx + 26, 32, 24, 44, 12, 12);
        }
        g2.setColor(new Color(78, 57, 49));
        g2.fillOval(cx - 22, 58, 6, 5); g2.fillOval(cx + 16, 58, 6, 5);
        g2.setColor(new Color(128, 78, 68)); g2.drawArc(cx - 13, 72, 26, 12, 190, 160);

        g2.setColor(p.firstGeneration ? new Color(39, 82, 94) : new Color(67, 111, 124));
        g2.fillRoundRect(cx - 82, 102, 164, 112, 34, 34);
        g2.setColor(new Color(245, 246, 238));
        g2.fillRoundRect(cx - 18, 108, 36, 92, 18, 18);

        g2.setColor(new Color(224, 178, 138));
        g2.fillRoundRect(cx - 112, 118, 34, 78, 17, 17);
        g2.fillRoundRect(cx + 78, 118, 34, 78, 17, 17);
        g2.setColor(p.firstGeneration ? NAVY : new Color(54, 91, 106));
        g2.fillRoundRect(cx - 62, 204, 48, 36, 14, 14);
        g2.fillRoundRect(cx + 14, 204, 48, 36, 14, 14);
        g2.dispose();
    }

    private void drawSetting(Graphics g, int w, int h, String title, String setting, GameData.Profile profile) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        String asset;
        switch (title) {
            case "A Quiet Apartment" -> asset = "personalized/01_empty_table.jpg";
            case "The Morning Meeting" -> asset = "personalized/02_office_meeting.jpg";
            case "The Application Pile" -> asset = "personalized/03_work_documents.jpg";
            case "The Community Counter" -> asset = "personalized/04_group_discussion.jpg";
            case "The Search Bar" -> asset = "personalized/05_laptop_search.jpg";
            case "The Holiday Invitation" -> asset = "personalized/06_indoor_gathering.jpg";
            case "Sunday on the Phone" -> asset = "personalized/07_video_call.jpg";
            case "The Empty Community Table" -> asset = "personalized/08_people_distributing_food.jpg";
            case "Caregiving After a Late Shift" -> asset = "personalized/09_financial_documents.jpg";
            case "Words She Has Not Said" -> asset = "personalized/10_stressed_couch.jpg";
            case "Two Tables" -> asset = "personalized/11_mother_daughter_food.jpg";
            case "The Career Conversation" -> asset = "personalized/12_father_son.jpg";
            case "Hallway Comment" -> asset = "personalized/13_bullying_classroom.jpg";
            case "The Heritage Event" -> asset = "personalized/14_student_from_behind.jpg";
            case "The Unspoken Feeling" -> asset = "personalized/15_student_notebook.jpg";
            case "The Comparison App" -> asset = "personalized/16_planner_phone.jpg";
            case "The Benefit Appointment" -> asset = "personalized/17_paperwork.jpg";
            case "The Group Chat" -> asset = "personalized/18_smartphone.jpg";
            case "A Parent's Question" -> asset = "personalized/19_family_meal.jpg";
            case "The Student Form" -> asset = "personalized/20_counselor_office.jpg";
            default -> asset = "community.jpg";
        }

        BufferedImage image = loadAsset(asset);
        if (image != null) {
            drawImageCover(g2, image, 0, 0, w, h);
            g2.setPaint(new GradientPaint(0, 0, new Color(25, 52, 78, 105), w, h, new Color(25, 52, 78, 20)));
            g2.fillRect(0, 0, w, h);
        } else {
            g2.setColor(new Color(205, 218, 218));
            g2.fillRect(0, 0, w, h);
        }
        g2.dispose();
    }

    private void drawCircularPortrait(Graphics g, int w, int h, GameData.Profile profile) {
        BufferedImage image = loadAsset(profile.firstGeneration ? "marisol.jpg" : "jordan.jpg");
        if (image == null) return;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Shape circle = new java.awt.geom.Ellipse2D.Float(4, 4, w - 8, h - 8);
        g2.setClip(circle);
        drawImageCover(g2, image, 4, 4, w - 8, h - 8);
        g2.setClip(null);
        g2.setColor(new Color(238, 244, 242, 235));
        g2.setStroke(new BasicStroke(4));
        g2.draw(circle);
        g2.dispose();
    }

    private BufferedImage loadAsset(String name) {
        BufferedImage cached = imageCache.get(name);
        if (cached != null) return cached;
        try {
            File file = new File("assets", name);
            if (!file.exists()) file = new File(System.getProperty("user.dir"), "assets/" + name);
            if (!file.exists()) return null;
            BufferedImage loaded = ImageIO.read(file);
            if (loaded != null) imageCache.put(name, loaded);
            return loaded;
        } catch (IOException e) {
            return null;
        }
    }

    private void drawImageCover(Graphics2D g2, BufferedImage image, int x, int y, int width, int height) {
        double scale = Math.max((double) width / image.getWidth(), (double) height / image.getHeight());
        int drawWidth = (int) Math.round(image.getWidth() * scale);
        int drawHeight = (int) Math.round(image.getHeight() * scale);
        int drawX = x + (width - drawWidth) / 2;
        int drawY = y + (height - drawHeight) / 2;
        g2.drawImage(image, drawX, drawY, drawWidth, drawHeight, null);
    }

    private void drawWelcomePortrait(Graphics g, int w, int h) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        BufferedImage welcome = loadAsset("community.jpg");
        if (welcome != null) {
            drawImageCover(g2, welcome, 0, 0, w, h);
            g2.setPaint(new GradientPaint(0, 0, new Color(25,52,78,120), w, h, new Color(25,52,78,20)));
            g2.fillRect(0, 0, w, h);
            g2.dispose();
            return;
        }
        g2.setPaint(new GradientPaint(0, 0, new Color(232,240,235), w, h, new Color(175,205,198)));
        g2.fillRect(0, 0, w, h);

        g2.setColor(new Color(255,255,255,175));
        g2.fillRoundRect(38, 70, w - 76, h - 130, 28, 28);
        g2.setColor(new Color(94,145,150));
        g2.fillRoundRect(58, 94, w - 116, 12, 6, 6);

        int cx = w / 2;
        g2.setColor(new Color(42,49,58)); g2.fillOval(cx - 72, 190, 144, 112);
        g2.setColor(new Color(224,178,138)); g2.fillOval(cx - 58, 205, 116, 132);
        g2.setColor(new Color(37,44,53));
        g2.fillOval(cx - 74, 182, 148, 82); g2.fillRoundRect(cx - 78, 212, 30, 72, 15,15); g2.fillRoundRect(cx+48,212,30,72,15,15);
        g2.setColor(new Color(55,92,104)); g2.fillRoundRect(cx - 105, 320, 210, 280, 52,52);
        g2.setColor(new Color(238,240,228)); g2.fillRoundRect(cx - 25, 332, 50, 230, 24,24);
        g2.setColor(new Color(82,58,50)); g2.fillOval(cx - 27, 255, 8,6); g2.fillOval(cx + 19,255,8,6);
        g2.setColor(new Color(125,76,68)); g2.drawArc(cx - 17, 270,34,16,195,150);
        g2.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
            new GameApp().setVisible(true);
        });
    }
}
