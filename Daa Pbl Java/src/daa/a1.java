package daa;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.*;

class Company {

    String companyName, role, lastDate;

    ArrayList<Question> questions = new ArrayList<>();

    public Company(String companyName, String role, String lastDate) {

        this.companyName = companyName;
        this.role = role;
        this.lastDate = lastDate;
    }

    @Override
    public String toString() {

        return companyName + " | " + role;
    }
}

class Candidate {

    String name, university, email;
    int age;

    public Candidate(String name, String university, String email, int age) {

        this.name = name;
        this.university = university;
        this.email = email;
        this.age = age;
    }
}

class Question {

    String question, answer;

    public Question(String question, String answer) {

        this.question = question;
        this.answer = answer;
    }
}

class Applicant {

    String candidateName, candidateEmail, companyName;
    int testScore, timeStamp;

    public Applicant(String candidateName, String candidateEmail, String companyName, int testScore, int timeStamp) {

        this.candidateName = candidateName;
        this.candidateEmail = candidateEmail;
        this.companyName = companyName;
        this.testScore = testScore;
        this.timeStamp = timeStamp;
    }
}

public class a1 extends JFrame {

    static ArrayList<Company> companies = new ArrayList<>();

    static HashMap<String, ArrayList<Applicant>> selectedList = new HashMap<>();

    static int globalTime = 0;

    JTextArea area;

    Color bgColor = new Color(245, 247, 255),
            headerColor = new Color(86, 58, 250),
            buttonColor = new Color(232, 62, 140);

    Font headingFont = new Font("Segoe UI", Font.BOLD, 34);

    public a1() {

        setTitle("Smart Job Allocation System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bgColor);

        JPanel topPanel = new JPanel();

        topPanel.setBackground(headerColor);
        topPanel.setPreferredSize(new Dimension(1000, 120));

        JLabel heading = new JLabel("SMART JOB ALLOCATION SYSTEM");

        heading.setFont(headingFont);
        heading.setForeground(Color.WHITE);

        topPanel.add(heading);

        add(topPanel, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        tabs.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JPanel companyPanel = new JPanel();

        companyPanel.setBackground(bgColor);

        JButton addCompany = createButton("Add Company");

        companyPanel.add(addCompany);

        addCompany.addActionListener(e -> companyPanel());

        JPanel candidatePanel = new JPanel();

        candidatePanel.setBackground(bgColor);

        JButton applyBtn = createButton("Apply as Candidate");

        candidatePanel.add(applyBtn);

        applyBtn.addActionListener(e -> candidatePanel());

        JPanel resultPanel = new JPanel(new BorderLayout());

        resultPanel.setBackground(bgColor);

        area = new JTextArea();

        area.setFont(new Font("Consolas", Font.PLAIN, 15));
        area.setEditable(false);
        area.setBorder(new EmptyBorder(15, 15, 15, 15));

        JButton viewBtn = createButton("Show Selected Candidates"),
                openFileBtn = createButton("Open Result File");

        JPanel btnPanel = new JPanel();

        btnPanel.setBackground(bgColor);

        btnPanel.add(viewBtn);
        btnPanel.add(openFileBtn);

        resultPanel.add(btnPanel, BorderLayout.NORTH);
        resultPanel.add(new JScrollPane(area), BorderLayout.CENTER);

        viewBtn.addActionListener(e -> viewSelected());

        openFileBtn.addActionListener(e -> {

            try {

                File file = new File("selected.txt");

                if (file.exists()) Desktop.getDesktop().open(file);

                else JOptionPane.showMessageDialog(this, "File not found");

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        tabs.add("Company Panel", companyPanel);
        tabs.add("Candidate Panel", candidatePanel);
        tabs.add("Results", resultPanel);

        add(tabs, BorderLayout.CENTER);

        setVisible(true);
    }

    JButton createButton(String text) {

        JButton btn = new JButton(text);

        btn.setFocusPainted(false);
        btn.setBackground(buttonColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setPreferredSize(new Dimension(260, 50));

        return btn;
    }

    void companyPanel() {

        String pass = JOptionPane.showInputDialog(this, "Enter Company Password");

        if (pass == null || !pass.equals("1234")) return;

        String name = JOptionPane.showInputDialog(this, "Company Name"),
                role = JOptionPane.showInputDialog(this, "Role"),
                date = JOptionPane.showInputDialog(this, "Last Date");

        Company c = new Company(name, role, date);

        int q = Integer.parseInt(JOptionPane.showInputDialog(this, "Questions Count"));

        for (int i = 0; i < q; i++) {

            String ques = JOptionPane.showInputDialog(this, "Question " + (i + 1)),
                    ans = JOptionPane.showInputDialog(this, "Correct Answer");

            c.questions.add(new Question(ques, ans.toLowerCase()));
        }

        companies.add(c);

        JOptionPane.showMessageDialog(this, "Company Added Successfully");
    }

    void candidatePanel() {

        String pass = JOptionPane.showInputDialog(this, "Enter Candidate Password");

        if (pass == null || !pass.equals("2040")) return;

        if (companies.isEmpty()) {

            JOptionPane.showMessageDialog(this, "No Companies Available");

            return;
        }

        String name = JOptionPane.showInputDialog(this, "Enter Name"),
                university = JOptionPane.showInputDialog(this, "Enter University"),
                email = JOptionPane.showInputDialog(this, "Enter Email");

        int age = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Age"));

        Candidate can = new Candidate(name, university, email, age);

        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        ArrayList<JCheckBox> checkBoxes = new ArrayList<>();

        for (Company c : companies) {

            JCheckBox cb = new JCheckBox(c.companyName + " | " + c.role);

            checkBoxes.add(cb);

            panel.add(cb);
        }

        JScrollPane scrollPane = new JScrollPane(panel);

        scrollPane.setPreferredSize(new Dimension(350, 220));

        int option = JOptionPane.showConfirmDialog(this, scrollPane, "Select Companies", JOptionPane.OK_CANCEL_OPTION);

        if (option != JOptionPane.OK_OPTION) return;

        ArrayList<Company> selectedCompanies = new ArrayList<>();

        for (int i = 0; i < checkBoxes.size(); i++) {

            if (checkBoxes.get(i).isSelected()) selectedCompanies.add(companies.get(i));
        }

        if (selectedCompanies.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please Select At Least One Company");

            return;
        }

        for (int i = 0; i < selectedCompanies.size(); i++) {

            Company c = selectedCompanies.get(i);

            JOptionPane.showMessageDialog(this, "Test Starting For " + c.companyName);

            int test = 0;

            for (Question q : c.questions) {

                String ans = JOptionPane.showInputDialog(this, q.question);

                if (ans != null && ans.toLowerCase().equals(q.answer)) test++;
            }

            // ================= MAIN FIX =================

            if (test > 0) {

                Applicant a = new Applicant(can.name, can.email, c.companyName, test, globalTime++);

                selectedList.putIfAbsent(c.companyName, new ArrayList<>());

                selectedList.get(c.companyName).add(a);

                sortApplicants(c.companyName);

                JOptionPane.showMessageDialog(this,
                        "Congratulations!\nYou are selected for " + c.companyName + "\nScore : " + test + "/" + c.questions.size());
            }

            else {

                JOptionPane.showMessageDialog(this, "Rejected In " + c.companyName + "\nAll Answers Were Wrong");
            }

            if (i < selectedCompanies.size() - 1)
                JOptionPane.showMessageDialog(this,
                        "Next Test Starting For " + selectedCompanies.get(i + 1).companyName);
        }

        saveToFile();

        JOptionPane.showMessageDialog(this, "Process Completed");
    }

    void sortApplicants(String company) {

        ArrayList<Applicant> apps = selectedList.get(company);

        Collections.sort(apps, (a, b) -> {

            if (a.testScore != b.testScore) return b.testScore - a.testScore;

            return a.timeStamp - b.timeStamp;
        });
    }

    void saveToFile() {

        try {

            BufferedWriter w = new BufferedWriter(new FileWriter("selected.txt"));

            for (String c : selectedList.keySet()) {

                w.write("\n====================================\n");
                w.write("COMPANY : " + c + "\n");
                w.write("====================================\n");

                for (Applicant a : selectedList.get(c)) {

                    w.write("Candidate : " + a.candidateName + "\n");
                    w.write("Email     : " + a.candidateEmail + "\n");
                    w.write("Score     : " + a.testScore + "\n");
                    w.write("------------------------------------\n");
                }
            }

            w.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    void viewSelected() {

        StringBuilder sb = new StringBuilder();

        for (String c : selectedList.keySet()) {

            sb.append("\n====================================\n");
            sb.append("COMPANY : ").append(c).append("\n");
            sb.append("====================================\n");

            for (Applicant a : selectedList.get(c)) {

                sb.append("Name  : ").append(a.candidateName).append("\n");
                sb.append("Email : ").append(a.candidateEmail).append("\n");
                sb.append("Score : ").append(a.testScore).append("\n");
                sb.append("------------------------------------\n");
            }
        }

        area.setText(sb.toString());
    }

    public static void main(String[] args) {

        new a1();
    }
}