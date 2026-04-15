import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TextCopier extends JFrame {
    private JTextField textField;
    private JButton button;
    private JLabel label;

    public TextCopier() {
        // Настройка окна
        setTitle("Копирование текста");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null); // Центрирование окна
        setLayout(new FlowLayout());

        // Создание компонентов
        textField = new JTextField(20);
        button = new JButton("Копировать");
        label = new JLabel("");

        // Добавление обработчика событий на кнопку
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textField.getText();
                label.setText(text);
            }
        });

        // Добавление компонентов в окно
        add(textField);
        add(button);
        add(label);
    }

    public static void main(String[] args) {
        // Запуск приложения в потоке Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                TextCopier app = new TextCopier();
                app.setVisible(true);
            }
        });
    }
}
