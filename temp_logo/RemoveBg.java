import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.Color;
import java.util.LinkedList;
import java.util.Queue;

public class RemoveBg {
    static class Point {
        int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }
    }

    public static void main(String[] args) {
        try {
            File inputFile = new File("c:/Users/Geetha/AndroidStudioProjects/ToothCare/temp_logo/orig_logo.png");
            BufferedImage img = ImageIO.read(inputFile);
            int width = img.getWidth();
            int height = img.getHeight();
            
            // Create a BufferedImage with alpha channel
            BufferedImage outImg = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    outImg.setRGB(x, y, img.getRGB(x, y));
                }
            }

            // BFS for flood fill from (0,0)
            boolean[][] visited = new boolean[width][height];
            Queue<Point> q = new LinkedList<>();
            
            // Add all boundary pixels to queue
            for (int x = 0; x < width; x++) {
                q.add(new Point(x, 0));
                q.add(new Point(x, height - 1));
            }
            for (int y = 0; y < height; y++) {
                q.add(new Point(0, y));
                q.add(new Point(width - 1, y));
            }

            int transparent = new Color(0, 0, 0, 0).getRGB();

            while (!q.isEmpty()) {
                Point p = q.poll();
                if (p.x < 0 || p.x >= width || p.y < 0 || p.y >= height) continue;
                if (visited[p.x][p.y]) continue;

                int rgb = img.getRGB(p.x, p.y);
                Color c = new Color(rgb, true);
                
                // If it's pure white or very close (anti-aliasing)
                if (c.getRed() > 240 && c.getGreen() > 240 && c.getBlue() > 240) {
                    visited[p.x][p.y] = true;
                    // Apply feathering: if very white, fully transparent.
                    // If near 240, partially transparent. (Simple for now: fully transparent)
                    outImg.setRGB(p.x, p.y, transparent);
                    
                    q.add(new Point(p.x + 1, p.y));
                    q.add(new Point(p.x - 1, p.y));
                    q.add(new Point(p.x, p.y + 1));
                    q.add(new Point(p.x, p.y - 1));
                    
                    // Add diagonals to catch anti-aliased corners
                    q.add(new Point(p.x + 1, p.y + 1));
                    q.add(new Point(p.x - 1, p.y - 1));
                    q.add(new Point(p.x + 1, p.y - 1));
                    q.add(new Point(p.x - 1, p.y + 1));
                }
            }

            File outputFile = new File("c:/Users/Geetha/AndroidStudioProjects/ToothCare/app/src/main/res/drawable/tooth_logo.png");
            ImageIO.write(outImg, "png", outputFile);
            System.out.println("Successfully removed background.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
