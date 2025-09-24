package lib;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class gui{
    
    // คลาส JPanel ที่แบ่งพื้นหลังซ้าย-ขวา
    static class SplitColorPanel extends JPanel {
        private Color leftColor;
        private Color rightColor;
        

        public SplitColorPanel(Color leftColor, Color rightColor) {
            this.leftColor = leftColor;
            this.rightColor = rightColor; 
            setLayout(null); //ปิด layout manager เพื่อกำหนดตำแหน่งเอง
        }
    protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            int width = getWidth();
            int height = getHeight();

            int leftWidth = (int)(width * 0.3);   // 30%
            int rightWidth = width - leftWidth;   // 70%

            // วาดฝั่งซ้าย 30%
            g.setColor(leftColor);
            g.fillRect(0, 0, leftWidth, height);

            // วาดฝั่งขวา 70%
            g.setColor(rightColor);
            g.fillRect(leftWidth, 0, rightWidth, height);

            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(Color.BLACK);
            float lineThickness = 3; // ปรับความหนาเส้น
            g2d.setStroke(new BasicStroke(lineThickness)); // ความหนาเส้น
            g2d.drawLine(leftWidth, 0, leftWidth, height); // วาดเส้นแนวตั้ง

            
        }
    }    

    

    public static void main(String[] args) {
        JFrame f = new JFrame("Exchange Money");
        f.setSize(620, 430); // กำหนดขนาด: กว้าง 800 x สูง 600 พิกเซล
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ปิดโปรแกรมเมื่อกดปิด
        f.setLocationRelativeTo(null); // จัดตำแหน่งให้อยู่กลางหน้าจอ

        Color left = new Color(102, 204, 255);  // Sky Blue
        Color right = new Color(153, 204, 255);  // Pastel Blue

        JPanel p = new SplitColorPanel(left, right);
        p.setBounds(0, 0, 620, 430);
       
        // JLabel: Currency Money
        JLabel l1 = new JLabel("Currency Money");
        l1.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
        l1.setForeground(Color.BLACK);
        l1.setBounds(300, 15, 200, 50); // เปลี่ยนตำแหน่ง Xขวาเพิ่ม Yลงเพิ่ม

        //JLabel: Amout
        JLabel l2 = new JLabel("Amount : ");
        l2.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l2.setForeground(Color.BLACK); 
        l2.setBounds(290,80,200,50); // เปลี่ยนตำแหน่ง

        // JLabel: To
        JLabel l3 = new JLabel(" To ");
        l3.setFont(new Font("Comic Sans MS", Font.BOLD, 18));

        l3.setForeground(Color.BLACK); 
        l3.setBounds(380,135,200,50); // เปลี่ยนตำแหน่ง

        // JTextField: กรอกเลข
        JTextField af = new JTextField();
        af.setBounds(390, 92, 150, 30); // เปลี่ยนตำแหน่ง
        // ใส่ได้แค่ตัวเลขเท่านั้น
        af.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) {
            e.consume();  // ไม่ให้พิมพ์ถ้าไม่ใช่ตัวเลข
        }
    }
});

        // JComboBox: รายการสกุลเงินต้นทาง
        String[] currencies1 = {"THB", "USD", "EUR", "JPY", "CNY"};
        JComboBox<String> currency1 = new JComboBox<>(currencies1);
        currency1.setBounds(270, 145, 100, 30); // เปลี่ยนตำแหน่ง

        // JComboBox: รายการสกุลเงินปลายทาง
        String[] currencies2 = {"USD", "EUR", "THB", "JPY", "CNY"};
        JComboBox<String> currency2 = new JComboBox<>(currencies2);
        currency2.setBounds(430, 145, 100, 30); // เปลี่ยนตำแหน่ง

        // JButton: กดแปลงค่าเงิน
        JButton b1 = new JButton("Convert");
        b1.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        b1.setForeground(Color.BLACK); 
        b1.setBounds(350,200,100,35); // เปลี่ยนตำแหน่ง

        // JLabel: ผลลัพธ์
        JLabel rl = new JLabel("Result will show here");
        rl.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        rl.setForeground(Color.DARK_GRAY);
        rl.setBounds(300, 250, 300, 30);

        //JLabel: History
        JLabel l4 = new JLabel("History");
        l4.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        l4.setForeground(Color.BLACK); 
        l4.setBounds(60,15,200,50); // เปลี่ยนตำแหน่ง

        // JButton: กดดูประวัติ
        JButton b2 = new JButton("Show");
        b2.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        b2.setForeground(Color.BLACK); 
        b2.setBounds(54,65,85,30); // เปลี่ยนตำแหน่ง
        
        //JLabel: Exchange rate
        JLabel l5 = new JLabel("Exchange rate");
        l5.setFont(new Font("Comic Sans MS", Font.BOLD, 19));
        l5.setForeground(Color.BLACK); 
        l5.setBounds(30,130,200,50); // เปลี่ยนตำแหน่ง

        // JButton: กดดูกราฟ
        JButton b3 = new JButton("Show");
        b3.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        b3.setForeground(Color.BLACK); 
        b3.setBounds(54,180,85,30); // เปลี่ยนตำแหน่ง

        // เพิ่ม JLabel เข้าไปใน panel
        p.add(l1);
        p.add(l2);
        p.add(l3);
        p.add(l4);
        p.add(l5);
        p.add(af);
        p.add(currency1);
        p.add(currency2);
        p.add(b1);
        p.add(b2);
        p.add(b3);
        p.add(rl);

        // ปิด layout manager ของ content pane แล้วเพิ่ม panel
        f.setLayout(null);
        f.add(p);
        f.setVisible(true);
    }
}

