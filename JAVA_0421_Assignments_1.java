import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class JAVA_0421_Assignments_1 {
    
    public static void main(String[] args) {
        try {
            File inputFile = new File("input.jpg");
            if (!inputFile.exists()) {
                System.out.println("找不到 input.jpg，請確認圖片已放置於正確目錄！");
                return;
            }
            BufferedImage originalImage = ImageIO.read(inputFile);

            int width = originalImage.getWidth();
            int height = originalImage.getHeight();

            BufferedImage edgeImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

            int[][] sobelX = {
                {-1,  0,  1},
                {-2,  0,  2},
                {-1,  0,  1}
            };

            int[][] sobelY = {
                { 1,  2,  1},
                { 0,  0,  0},
                {-1, -2, -1}
            };

            System.out.println("開始進行邊緣偵測運算...");

            for (int y = 1; y < height - 1; y++) {
                for (int x = 1; x < width - 1; x++) {
                    int pixelX = 0;
                    int pixelY = 0;

                    for (int i = -1; i <= 1; i++) {
                        for (int j = -1; j <= 1; j++) {

                            Color color = new Color(originalImage.getRGB(x + j, y + i));
                            

                            int gray = (color.getRed() + color.getGreen() + color.getBlue()) / 3;


                            pixelX += gray * sobelX[i + 1][j + 1];
                            pixelY += gray * sobelY[i + 1][j + 1];
                        }
                    }

                    int magnitude = (int) Math.sqrt((pixelX * pixelX) + (pixelY * pixelY));

                    if (magnitude > 255) magnitude = 255;
                    if (magnitude < 0) magnitude = 0;

                    Color newColor = new Color(magnitude, magnitude, magnitude);
                    edgeImage.setRGB(x, y, newColor.getRGB());
                }
            }

            File outputFile = new File("output.png");
            ImageIO.write(edgeImage, "png", outputFile);
            System.out.println("邊緣偵測完成！圖片已儲存為 output.png");

            showImages(originalImage, edgeImage);

        } catch (Exception e) {
            System.out.println("執行過程中發生錯誤：");
            e.printStackTrace();
        }
    }

    private static void showImages(BufferedImage img1, BufferedImage img2) {
        JFrame frame = new JFrame("Edge Detection Result (JAVA_0421_Assignments_1)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        int frameWidth = img1.getWidth() * 2 + 50;
        int frameHeight = img1.getHeight() + 60;
        frame.setSize(frameWidth, frameHeight);
        frame.setLayout(null);

        JLabel label1 = new JLabel(new ImageIcon(img1));
        label1.setBounds(10, 10, img1.getWidth(), img1.getHeight());
        frame.add(label1);

        JLabel label2 = new JLabel(new ImageIcon(img2));
        label2.setBounds(img1.getWidth() + 20, 10, img2.getWidth(), img2.getHeight());
        frame.add(label2);

        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }
}