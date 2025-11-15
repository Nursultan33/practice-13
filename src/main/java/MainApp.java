import java.io.*;
import java.nio.charset.StandardCharsets;

public class MainApp {

    public static void main(String[] args) throws FileNotFoundException {
        String data = "Hello World!";
        FileOutputStream out = new FileOutputStream("out1.txt");
        BufferedOutputStream outB = new BufferedOutputStream(out);
        try (outB) {
            byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
            for (int i = 0; i < buffer.length; i++) {
                outB.write(buffer[i]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Запись в файл через байтовый массив:
        String data = "Hello World!";
        FileOutputStream out = new FileOutputStream("out1.txt");
        try (out) {
            byte[] buffer = data.getBytes((StandardCharsets.UTF_8));
            out.write(buffer);
        } catch (IOException e) {
            e.printStackTrace();
        }

        Побайтовая запись в файл:
        String data = "Hello World!";
        FileOutputStream out = new FileOutputStream("out1.txt");
        try (out) {
            byte[] buffer = data.getBytes((StandardCharsets.UTF_8));
            for (int i = 0; i < buffer.length; i++) {
                out.write(buffer[i]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Чтение с учетом кодировки (по символьно):
        FileInputStream in1 = new FileInputStream("demo.txt");
        BufferedInputStream inB = new BufferedInputStream(in1);
        try (InputStreamReader in = new InputStreamReader(inB)){
            int n = in.read();
            while (n != -1) {
                System.out.print(((char) n));
                n = in.read();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Буферизованное чтение:
        FileInputStream in1 = new FileInputStream("demo.txt");
        BufferedInputStream in = new BufferedInputStream(in1);
        try (in){
            int n = in.read();
            while (n != -1) {
                System.out.print(((char) n));
                n = in.read();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileInputStream in = new FileInputStream("demo.txt")){
            byte[] buf = new byte[64];
            int n = in.read(buf);
            while (n > 0 ) {
                System.out.println("Read: " + n);
                System.out.print(new String(buf, 0, n));
                n = in.read(buf);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileInputStream in = new FileInputStream("demo.txt")){
            int n = in.read();
            while (n != -1) {
                System.out.print(((char) n));
                n = in.read();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
