import javax.swing.*;
import java.awt.*;

public class Dashboard extends JPanel {
    private MainFrame mainFrame;

    public Dashboard(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );
    }
}
