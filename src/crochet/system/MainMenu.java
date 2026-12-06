/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crochet.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BoxLayout;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

/**
 *
 * @author lbh20b
 */
public class MainMenu extends javax.swing.JFrame {
    //load file to records
    Utils u1 = new Utils();
    public int mainbodyfontsize = 15;
    public Font changedfont = new Font("Century Gothic",Font.PLAIN,mainbodyfontsize);
    public String username;
    public String fullname;
    public String email;
    public String DOB;
    public boolean admin;
    public String address;
    public String postcode;
    public String rating;
   
    //ArrayList<String> labels = new ArrayList<String>();
    
    /**
     * Creates new form MainMenu
     */
    
    public MainMenu(int TabIndex){
        initComponents();
        MenusTabs.setBackgroundAt(0, new Color(255,255,255));
        MenusTabs.setBackgroundAt(1, new Color(255,144,159)); //pink
        MenusTabs.setBackgroundAt(2, new Color(129,244,225)); //green
        MenusTabs.setBackgroundAt(3, new Color(86,203,249)); //blue
        MenusTabs.setBackgroundAt(4, new Color(255,144,159));
        
        MenusTabs.setSelectedIndex(TabIndex);
        
        AdvicePanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        AllAdvicePanel.setLayout(new BoxLayout(AllAdvicePanel, BoxLayout.Y_AXIS));
        AllAdvicePanel.setLayout(new GridLayout(0, 3, 10, 10));
        
        ItemsForsSalePanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        AllItemsPanel.setLayout(new BoxLayout(AllItemsPanel, BoxLayout.Y_AXIS));
        AllItemsPanel.setLayout(new GridLayout(0, 3, 0, 5));
        
        TutorialsPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        AllTutorialsPanel.setLayout(new BoxLayout(AllTutorialsPanel, BoxLayout.Y_AXIS));
        AllTutorialsPanel.setLayout(new GridLayout(0, 3, 10, 10));
        
        UnitLabel1.setText((String) UnitCombo.getSelectedItem());
        UnitLabel2.setText((String) UnitCombo.getSelectedItem());
        
        try{
            FileReader fr = new FileReader("User.txt");
            BufferedReader br = new BufferedReader(fr);
            String[] contents = br.readLine().split(",");
            // contents example: username, first name, last name, email, phone no., dob, address, postcode, country, admin
            username = contents[0];
            fullname = contents[1]+" "+contents[2];
            DOB = contents[5];
            email = contents[3];
            admin = Boolean.parseBoolean(contents[9]);
            address = contents[6];
            postcode = contents[7];
            rating = contents[10];
            //System.out.println(username+","+fullname+","+DOB+","+admin+","+address+","+postcode);
        }
        catch(IOException e){
            System.out.println("No user file");
        }
        
        UsernameLabel.setText(username);
            if(admin){
                AdminLabel.setText("Admin");
            }
            else{
                AdminLabel.setText("User");
            }
     
    }
    
    public void loadAdviceItems() throws FileNotFoundException, IOException{
        //should read from a record instead
        AllAdvicePanel.removeAll();
        FileReader fr = new FileReader("Advice.txt");
        BufferedReader br = new BufferedReader(fr);
        String line;
        while((line=br.readLine())!=null){
            String[] items = line.split(",");
            AdviceBoxPanel adviceItem = new AdviceBoxPanel();
            adviceItem.setData(items[1], items[2], items[4], items[0]);
            if(Integer.parseInt(items[5])<=3){
                AllAdvicePanel.add(adviceItem);
            }
        }
        AllAdvicePanel.revalidate();
        AllAdvicePanel.repaint();
        AdvicePanel.revalidate();
        AdvicePanel.repaint();
    }
    
    public void loadProducts() throws FileNotFoundException, IOException{
        //should read from a record instead
        AllItemsPanel.removeAll();
        FileReader fr = new FileReader("ProductsForSale.txt");
        BufferedReader br = new BufferedReader(fr);
        String line;
        while((line=br.readLine())!=null){
            String[] items = line.split(",");
            ProductBoxPanel productBox = new ProductBoxPanel();
            productBox.setData(items[1], items[3], items[2], items[0]);
            AllItemsPanel.add(productBox);
        }
        AllItemsPanel.revalidate();
        AllItemsPanel.repaint();
        ItemsForsSalePanel.revalidate();
        ItemsForsSalePanel.repaint();
    }
    


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        AdvicePanel1 = new javax.swing.JScrollPane();
        AllAdvicePanel1 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        MenusTabs = new javax.swing.JTabbedPane();
        MainMenuTab = new javax.swing.JPanel();
        MainmenuSearchbar = new javax.swing.JTextField();
        CreatePatternsTab = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        UnitCombo = new javax.swing.JComboBox<>();
        Widthtxt = new javax.swing.JTextField();
        Heighttxt = new javax.swing.JTextField();
        UnitLabel1 = new javax.swing.JLabel();
        UnitLabel2 = new javax.swing.JLabel();
        GridSizetxt = new javax.swing.JTextField();
        NoColourstxt = new javax.swing.JTextField();
        StitchCombo = new javax.swing.JComboBox<>();
        DifficultyCombo = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        UploadImageButton = new javax.swing.JButton();
        ContinueButton = new javax.swing.JButton();
        AdviceTab = new javax.swing.JPanel();
        AdviceSearchBar = new javax.swing.JTextField();
        AddAdviceButton = new javax.swing.JButton();
        AdvicePanel = new javax.swing.JScrollPane();
        AllAdvicePanel = new javax.swing.JPanel();
        BuySellTab = new javax.swing.JPanel();
        BuysSellSearchBar = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        ItemsforsaleButton = new javax.swing.JButton();
        ItemsForsSalePanel = new javax.swing.JScrollPane();
        AllItemsPanel = new javax.swing.JPanel();
        TutorialsTab = new javax.swing.JPanel();
        TutorialSearchbar = new javax.swing.JTextField();
        TutorialsPanel = new javax.swing.JScrollPane();
        AllTutorialsPanel = new javax.swing.JPanel();
        BasketButton = new javax.swing.JButton();
        SettingsButton = new javax.swing.JButton();
        ProfileButton = new javax.swing.JButton();
        UsernameLabel = new javax.swing.JLabel();
        AdminLabel = new javax.swing.JLabel();
        HeadingButton = new javax.swing.JButton();
        AdminmenuButton = new javax.swing.JButton();

        jTabbedPane1.addTab("tab1", jTabbedPane2);

        AllAdvicePanel1.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout AllAdvicePanel1Layout = new javax.swing.GroupLayout(AllAdvicePanel1);
        AllAdvicePanel1.setLayout(AllAdvicePanel1Layout);
        AllAdvicePanel1Layout.setHorizontalGroup(
            AllAdvicePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 986, Short.MAX_VALUE)
        );
        AllAdvicePanel1Layout.setVerticalGroup(
            AllAdvicePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 396, Short.MAX_VALUE)
        );

        AdvicePanel1.setViewportView(AllAdvicePanel1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        MenusTabs.setBackground(new java.awt.Color(255, 255, 255));
        MenusTabs.setFont(new java.awt.Font("Century Gothic", 0, 25)); // NOI18N
        MenusTabs.setVerifyInputWhenFocusTarget(false);

        MainMenuTab.setBackground(new java.awt.Color(255, 255, 255));

        MainmenuSearchbar.setFont(new java.awt.Font("Century Gothic", 0, 25)); // NOI18N
        MainmenuSearchbar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        MainmenuSearchbar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MainmenuSearchbarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout MainMenuTabLayout = new javax.swing.GroupLayout(MainMenuTab);
        MainMenuTab.setLayout(MainMenuTabLayout);
        MainMenuTabLayout.setHorizontalGroup(
            MainMenuTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MainMenuTabLayout.createSequentialGroup()
                .addContainerGap(126, Short.MAX_VALUE)
                .addComponent(MainmenuSearchbar, javax.swing.GroupLayout.PREFERRED_SIZE, 805, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(96, 96, 96))
        );
        MainMenuTabLayout.setVerticalGroup(
            MainMenuTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainMenuTabLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(MainmenuSearchbar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(461, Short.MAX_VALUE))
        );

        MenusTabs.addTab("Main Menu", MainMenuTab);

        CreatePatternsTab.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Century Gothic", 1, 25)); // NOI18N
        jLabel1.setText("Freehand");

        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        jLabel3.setText("Unit");

        jLabel4.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        jLabel4.setText("Width");

        jLabel5.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        jLabel5.setText("Height");

        jLabel6.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        jLabel6.setText("Grid size (width x height)");

        jLabel7.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        jLabel7.setText("Number of colours");

        jLabel8.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        jLabel8.setText("Stitch");

        jLabel9.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        jLabel9.setText("Difficulty level");

        UnitCombo.setFont(new java.awt.Font("Century Gothic", 0, 15)); // NOI18N
        UnitCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "mm", "cm", "m", "inch", "ft" }));
        UnitCombo.setOpaque(true);
        UnitCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UnitComboActionPerformed(evt);
            }
        });

        Widthtxt.setFont(new java.awt.Font("Century Gothic", 0, 15)); // NOI18N
        Widthtxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                WidthtxtActionPerformed(evt);
            }
        });

        Heighttxt.setFont(new java.awt.Font("Century Gothic", 0, 15)); // NOI18N
        Heighttxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HeighttxtActionPerformed(evt);
            }
        });

        UnitLabel1.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        UnitLabel1.setText("[unit]");

        UnitLabel2.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        UnitLabel2.setText("[unit]");

        GridSizetxt.setFont(new java.awt.Font("Century Gothic", 0, 15)); // NOI18N
        GridSizetxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GridSizetxtActionPerformed(evt);
            }
        });

        NoColourstxt.setFont(new java.awt.Font("Century Gothic", 0, 15)); // NOI18N
        NoColourstxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NoColourstxtActionPerformed(evt);
            }
        });

        StitchCombo.setFont(new java.awt.Font("Century Gothic", 0, 15)); // NOI18N
        StitchCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "sc", "dc", "st", "slst", "hdc", "tc" }));
        StitchCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StitchComboActionPerformed(evt);
            }
        });

        DifficultyCombo.setFont(new java.awt.Font("Century Gothic", 0, 15)); // NOI18N
        DifficultyCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Beginner", "Easy", "Intermediate", "Advanced" }));
        DifficultyCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DifficultyComboActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Century Gothic", 1, 25)); // NOI18N
        jLabel10.setText("Upload an image instead:");

        UploadImageButton.setFont(new java.awt.Font("Century Gothic", 0, 20)); // NOI18N
        UploadImageButton.setText("Upload image");
        UploadImageButton.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        UploadImageButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UploadImageButtonActionPerformed(evt);
            }
        });

        ContinueButton.setBackground(new java.awt.Color(255, 144, 159));
        ContinueButton.setFont(new java.awt.Font("Century Gothic", 0, 25)); // NOI18N
        ContinueButton.setText("Continue");
        ContinueButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ContinueButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout CreatePatternsTabLayout = new javax.swing.GroupLayout(CreatePatternsTab);
        CreatePatternsTab.setLayout(CreatePatternsTabLayout);
        CreatePatternsTabLayout.setHorizontalGroup(
            CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 76, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(UnitCombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Widthtxt)
                            .addComponent(Heighttxt))
                        .addGap(18, 18, 18)
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(UnitLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                                .addComponent(UnitLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(18, 18, 18)
                                .addComponent(GridSizetxt, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(StitchCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(DifficultyCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(NoColourstxt, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 92, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 98, Short.MAX_VALUE)
                .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UploadImageButton, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(173, 173, 173))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, CreatePatternsTabLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ContinueButton)
                .addGap(280, 280, 280))
        );
        CreatePatternsTabLayout.setVerticalGroup(
            CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel10))
                .addGap(18, 18, 18)
                .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CreatePatternsTabLayout.createSequentialGroup()
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(UnitCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(Widthtxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(UnitLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(Heighttxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(UnitLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(GridSizetxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(NoColourstxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(StitchCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(CreatePatternsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(DifficultyCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(UploadImageButton, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(ContinueButton)
                .addContainerGap(138, Short.MAX_VALUE))
        );

        MenusTabs.addTab("Create Patterns", CreatePatternsTab);

        AdviceTab.setBackground(new java.awt.Color(255, 255, 255));

        AdviceSearchBar.setFont(new java.awt.Font("Century Gothic", 0, 25)); // NOI18N
        AdviceSearchBar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(129, 244, 225)));
        AdviceSearchBar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AdviceSearchBarActionPerformed(evt);
            }
        });

        AddAdviceButton.setBackground(new java.awt.Color(129, 244, 225));
        AddAdviceButton.setFont(new java.awt.Font("Century Gothic", 0, 25)); // NOI18N
        AddAdviceButton.setText("Add your own advice");
        AddAdviceButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddAdviceButtonActionPerformed(evt);
            }
        });

        AllAdvicePanel.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout AllAdvicePanelLayout = new javax.swing.GroupLayout(AllAdvicePanel);
        AllAdvicePanel.setLayout(AllAdvicePanelLayout);
        AllAdvicePanelLayout.setHorizontalGroup(
            AllAdvicePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1039, Short.MAX_VALUE)
        );
        AllAdvicePanelLayout.setVerticalGroup(
            AllAdvicePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 396, Short.MAX_VALUE)
        );

        AdvicePanel.setViewportView(AllAdvicePanel);

        javax.swing.GroupLayout AdviceTabLayout = new javax.swing.GroupLayout(AdviceTab);
        AdviceTab.setLayout(AdviceTabLayout);
        AdviceTabLayout.setHorizontalGroup(
            AdviceTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AdviceTabLayout.createSequentialGroup()
                .addGap(348, 348, 348)
                .addComponent(AddAdviceButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AdviceTabLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(AdviceSearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, 805, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(96, 96, 96))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AdviceTabLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(AdvicePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1015, Short.MAX_VALUE)
                .addContainerGap())
        );
        AdviceTabLayout.setVerticalGroup(
            AdviceTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AdviceTabLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(AdviceSearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AddAdviceButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(AdvicePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 398, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        MenusTabs.addTab("Advice", AdviceTab);

        BuySellTab.setBackground(new java.awt.Color(255, 255, 255));

        BuysSellSearchBar.setFont(new java.awt.Font("Century Gothic", 0, 25)); // NOI18N
        BuysSellSearchBar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(86, 203, 249)));
        BuysSellSearchBar.setCaretColor(new java.awt.Color(255, 255, 204));
        BuysSellSearchBar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BuysSellSearchBarActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 25)); // NOI18N
        jLabel2.setText("Items for sale");

        ItemsforsaleButton.setBackground(new java.awt.Color(86, 203, 249));
        ItemsforsaleButton.setFont(new java.awt.Font("Century Gothic", 0, 25)); // NOI18N
        ItemsforsaleButton.setText("Sell an item");
        ItemsforsaleButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ItemsforsaleButtonActionPerformed(evt);
            }
        });

        ItemsForsSalePanel.setBackground(new java.awt.Color(255, 255, 255));

        AllItemsPanel.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout AllItemsPanelLayout = new javax.swing.GroupLayout(AllItemsPanel);
        AllItemsPanel.setLayout(AllItemsPanelLayout);
        AllItemsPanelLayout.setHorizontalGroup(
            AllItemsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1017, Short.MAX_VALUE)
        );
        AllItemsPanelLayout.setVerticalGroup(
            AllItemsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 405, Short.MAX_VALUE)
        );

        ItemsForsSalePanel.setViewportView(AllItemsPanel);

        javax.swing.GroupLayout BuySellTabLayout = new javax.swing.GroupLayout(BuySellTab);
        BuySellTab.setLayout(BuySellTabLayout);
        BuySellTabLayout.setHorizontalGroup(
            BuySellTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BuySellTabLayout.createSequentialGroup()
                .addContainerGap(126, Short.MAX_VALUE)
                .addComponent(BuysSellSearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, 805, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(96, 96, 96))
            .addGroup(BuySellTabLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(BuySellTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BuySellTabLayout.createSequentialGroup()
                        .addComponent(ItemsForsSalePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1003, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(BuySellTabLayout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ItemsforsaleButton)
                        .addGap(55, 55, 55))))
        );
        BuySellTabLayout.setVerticalGroup(
            BuySellTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BuySellTabLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(BuysSellSearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(BuySellTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(ItemsforsaleButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ItemsForsSalePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 392, Short.MAX_VALUE)
                .addContainerGap())
        );

        MenusTabs.addTab("Buy/Sell", BuySellTab);

        TutorialsTab.setBackground(new java.awt.Color(255, 255, 255));

        TutorialSearchbar.setFont(new java.awt.Font("Century Gothic", 0, 25)); // NOI18N
        TutorialSearchbar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 144, 159)));
        TutorialSearchbar.setCaretColor(new java.awt.Color(255, 255, 204));
        TutorialSearchbar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TutorialSearchbarActionPerformed(evt);
            }
        });

        TutorialsPanel.setBackground(new java.awt.Color(255, 255, 255));

        AllTutorialsPanel.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout AllTutorialsPanelLayout = new javax.swing.GroupLayout(AllTutorialsPanel);
        AllTutorialsPanel.setLayout(AllTutorialsPanelLayout);
        AllTutorialsPanelLayout.setHorizontalGroup(
            AllTutorialsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 977, Short.MAX_VALUE)
        );
        AllTutorialsPanelLayout.setVerticalGroup(
            AllTutorialsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 405, Short.MAX_VALUE)
        );

        TutorialsPanel.setViewportView(AllTutorialsPanel);

        javax.swing.GroupLayout TutorialsTabLayout = new javax.swing.GroupLayout(TutorialsTab);
        TutorialsTab.setLayout(TutorialsTabLayout);
        TutorialsTabLayout.setHorizontalGroup(
            TutorialsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TutorialsTabLayout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(TutorialsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, TutorialsTabLayout.createSequentialGroup()
                        .addComponent(TutorialSearchbar, javax.swing.GroupLayout.PREFERRED_SIZE, 805, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(96, 96, 96))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, TutorialsTabLayout.createSequentialGroup()
                        .addComponent(TutorialsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 979, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36))))
        );
        TutorialsTabLayout.setVerticalGroup(
            TutorialsTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TutorialsTabLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(TutorialSearchbar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(TutorialsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 392, Short.MAX_VALUE)
                .addGap(51, 51, 51))
        );

        MenusTabs.addTab("Tutorials", TutorialsTab);

        BasketButton.setBackground(new java.awt.Color(255, 222, 89));
        BasketButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/crochet/system/basketIconBG.png"))); // NOI18N
        BasketButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BasketButtonActionPerformed(evt);
            }
        });

        SettingsButton.setBackground(new java.awt.Color(217, 217, 217));
        SettingsButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/crochet/system/settingsIconBG (1).png"))); // NOI18N
        SettingsButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SettingsButtonActionPerformed(evt);
            }
        });

        ProfileButton.setBackground(new java.awt.Color(217, 217, 217));
        ProfileButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/crochet/system/profileIconBG.png"))); // NOI18N
        ProfileButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProfileButtonActionPerformed(evt);
            }
        });

        UsernameLabel.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        UsernameLabel.setText("Username");

        AdminLabel.setFont(new java.awt.Font("Century Gothic", 0, 15)); // NOI18N
        AdminLabel.setText("Admin");

        HeadingButton.setFont(new java.awt.Font("Century Gothic", 1, 25)); // NOI18N
        HeadingButton.setText("Crochet system name");
        HeadingButton.setBorder(null);
        HeadingButton.setContentAreaFilled(false);
        HeadingButton.setFocusPainted(false);
        HeadingButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HeadingButtonActionPerformed(evt);
            }
        });

        AdminmenuButton.setBackground(new java.awt.Color(153, 51, 255));
        AdminmenuButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/crochet/system/graphbg (2).png"))); // NOI18N
        AdminmenuButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AdminmenuButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(ProfileButton, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(AdminLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(UsernameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(HeadingButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(AdminmenuButton, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(174, 174, 174)))
                .addComponent(BasketButton, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63)
                .addComponent(SettingsButton, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(MenusTabs)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(HeadingButton)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ProfileButton, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(UsernameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(AdminLabel))))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(AdminmenuButton, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(SettingsButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(BasketButton, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(11, 11, 11)
                .addComponent(MenusTabs)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BasketButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BasketButtonActionPerformed
        BasketMenu basketmenu = new BasketMenu();
        try {
            basketmenu.loadBasketItems();
        } catch (IOException ex) {
            Logger.getLogger(MainMenu.class.getName()).log(Level.SEVERE, null, ex);
        }
        basketmenu.setVisible(true);
    }//GEN-LAST:event_BasketButtonActionPerformed

    private void SettingsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsButtonActionPerformed
        SettingsMenu settingsmenu = new SettingsMenu();
        settingsmenu.setVisible(true);
    }//GEN-LAST:event_SettingsButtonActionPerformed

    private void ProfileButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProfileButtonActionPerformed
    ProfileMenu profilemenu = new ProfileMenu();
       try {
            profilemenu.loadProjects();
        } catch (IOException ex) {
            Logger.getLogger(MainMenu.class.getName()).log(Level.SEVERE, null, ex);
        }
        profilemenu.setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_ProfileButtonActionPerformed

    private void AdviceSearchBarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdviceSearchBarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AdviceSearchBarActionPerformed

    private void BuysSellSearchBarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuysSellSearchBarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BuysSellSearchBarActionPerformed

    private void HeadingButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HeadingButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_HeadingButtonActionPerformed

    private void MainmenuSearchbarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MainmenuSearchbarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MainmenuSearchbarActionPerformed

    private void AdminmenuButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdminmenuButtonActionPerformed
        AdminMenu adminmenu = new AdminMenu();
        adminmenu.setVisible(true);
    }//GEN-LAST:event_AdminmenuButtonActionPerformed

    private void TutorialSearchbarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TutorialSearchbarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TutorialSearchbarActionPerformed

    private void ItemsforsaleButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemsforsaleButtonActionPerformed
        SellingitemsForm sellingform = new SellingitemsForm();
        sellingform.setVisible(true);
    }//GEN-LAST:event_ItemsforsaleButtonActionPerformed

    private void AddAdviceButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddAdviceButtonActionPerformed
        NewAdviceForm adviceform = new NewAdviceForm();
        adviceform.setVisible(true);
    }//GEN-LAST:event_AddAdviceButtonActionPerformed

    private void WidthtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WidthtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_WidthtxtActionPerformed

    private void HeighttxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HeighttxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_HeighttxtActionPerformed

    private void UnitComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UnitComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UnitComboActionPerformed

    private void GridSizetxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GridSizetxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_GridSizetxtActionPerformed

    private void NoColourstxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NoColourstxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoColourstxtActionPerformed

    private void StitchComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StitchComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StitchComboActionPerformed

    private void DifficultyComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DifficultyComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DifficultyComboActionPerformed

    private void UploadImageButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UploadImageButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UploadImageButtonActionPerformed

    private void ContinueButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ContinueButtonActionPerformed
        String unit = String.valueOf(UnitCombo.getSelectedItem());
        String width = Widthtxt.getText();
        String height = Heighttxt.getText();
        String gridsize = GridSizetxt.getText();
        String noColour = NoColourstxt.getText();
        String stitch = String.valueOf(StitchCombo.getSelectedItem());
        String level = String.valueOf(DifficultyCombo.getSelectedItem());
        boolean SizeValidation = false;
        boolean CheckInts = false;
        
        int gridWidth = 0;
        int gridHeight = 0;
        if(gridsize.contains("x") && gridsize.split("x").length==2){                  
            try{
                gridWidth = Integer.parseInt(gridsize.split("x")[0]);
                gridHeight = Integer.parseInt(gridsize.split("x")[1]);
                SizeValidation = true;
            }
            catch(NumberFormatException e){
                JOptionPane.showMessageDialog(rootPane,"Error! Size must be in the format 'WxH', where width and height are integers!");
            }
        }
        else{
             JOptionPane.showMessageDialog(rootPane,"Error! Size must be in the format 'WxH', where width and height are integers!");
        }
        
        int numwidth = 0;
        int numheight = 0;
        int numcolours = 0;
        try{
            numwidth = Integer.parseInt(width);
            numheight = Integer.parseInt(height);
            numcolours = Integer.parseInt(noColour);
            CheckInts = true;
        }
        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(rootPane,"Error! Width, height and number of colours must be an integer!");
        }
        
        if(SizeValidation && CheckInts){
            FreehandPatternForm freehand = new FreehandPatternForm();
            int totalSquares = gridWidth*gridHeight;
            freehand.addSquare(totalSquares,gridWidth);
            freehand.addColourSquare(numcolours);
            freehand.setVisible(true);
        }
    }//GEN-LAST:event_ContinueButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainMenu(0).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddAdviceButton;
    private javax.swing.JLabel AdminLabel;
    private javax.swing.JButton AdminmenuButton;
    private javax.swing.JScrollPane AdvicePanel;
    private javax.swing.JScrollPane AdvicePanel1;
    private javax.swing.JTextField AdviceSearchBar;
    private javax.swing.JPanel AdviceTab;
    private javax.swing.JPanel AllAdvicePanel;
    private javax.swing.JPanel AllAdvicePanel1;
    private javax.swing.JPanel AllItemsPanel;
    private javax.swing.JPanel AllTutorialsPanel;
    private javax.swing.JButton BasketButton;
    private javax.swing.JPanel BuySellTab;
    private javax.swing.JTextField BuysSellSearchBar;
    private javax.swing.JButton ContinueButton;
    private javax.swing.JPanel CreatePatternsTab;
    private javax.swing.JComboBox<String> DifficultyCombo;
    private javax.swing.JTextField GridSizetxt;
    private javax.swing.JButton HeadingButton;
    private javax.swing.JTextField Heighttxt;
    private javax.swing.JScrollPane ItemsForsSalePanel;
    private javax.swing.JButton ItemsforsaleButton;
    private javax.swing.JPanel MainMenuTab;
    private javax.swing.JTextField MainmenuSearchbar;
    private javax.swing.JTabbedPane MenusTabs;
    private javax.swing.JTextField NoColourstxt;
    private javax.swing.JButton ProfileButton;
    private javax.swing.JButton SettingsButton;
    private javax.swing.JComboBox<String> StitchCombo;
    private javax.swing.JTextField TutorialSearchbar;
    private javax.swing.JScrollPane TutorialsPanel;
    private javax.swing.JPanel TutorialsTab;
    private javax.swing.JComboBox<String> UnitCombo;
    private javax.swing.JLabel UnitLabel1;
    private javax.swing.JLabel UnitLabel2;
    private javax.swing.JButton UploadImageButton;
    private javax.swing.JLabel UsernameLabel;
    private javax.swing.JTextField Widthtxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    // End of variables declaration//GEN-END:variables
    
}
