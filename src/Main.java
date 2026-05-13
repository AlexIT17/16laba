import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    public static void main(String[] args) {
        String path_to_code = "C://Users//Sasha//IdeaProjects//lab16//Прог.код.txt";
        String path_in_newfile = "C://Users//Sasha//IdeaProjects//lab16//lab16.txt";
        File file = new File(path_in_newfile);
        File filecode = new File(path_to_code);

        try {
            if (filecode.exists()) {
                System.out.println("Файл с кодом есть");
                try (FileReader fr = new FileReader(filecode)) {
                    StringBuilder sb = new StringBuilder();
                    int code = -1;
                    while ((code = fr.read()) != -1) {
                        sb.append(Character.toChars(code));
                    }
                    String result = sb.toString().replaceAll("//.*|/\\*(\\s|.)*?\\s\\*/", "");
                    System.out.println(result);

                    try {
                        if (file.createNewFile()) {
                            System.out.println("Файл создан");
                        } else {
                            System.out.println("Файл уже существует");
                        }
                        try (FileWriter fw = new FileWriter(file)) {
                            for (int i = 0; i < result.length(); i++) {
                                fw.write(result.charAt(i));
                            }
                        } catch (IOException ex) {
                            System.out.println(ex.getMessage());
                        }
                    } catch (IOException ex) {
                        System.out.println(ex.getMessage());
                    }
                } catch (IOException ex) {
                    System.out.println(ex.getMessage());
                }
            } else {
                System.out.println("Файла с кодом нет");
            }
        } catch (
                Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}