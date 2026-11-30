import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Homework9 {
    public static void main(String[] args) {
        String id, pw;
        Scanner sc = new Scanner(System.in);
        Map<String, String> ip = new HashMap<>();


        File file = new File("db.txt");
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNext()) {
                String fileId = fileScanner.next().trim();
                if (fileScanner.hasNext()) {
                    String filePw = fileScanner.next().trim();
                    ip.put(fileId, filePw);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("db.txt 파일을 찾을 수 없습니다. 프로젝트 루트(또는 실행 위치)에 db.txt를 배치해주세요.");
            sc.close();
            return;
        }

        while (true) {
            System.out.println("id 와 password 를 입력해주세요.\n");
            System.out.println("id: ");
            id = sc.next();
            id = id.trim();

            if (ip.containsKey(id)) {
                System.out.println("pw: ");
                pw = sc.next();
                pw = pw.trim();

                if (ip.get(id).equals(pw)) {
                    System.out.println("id와 비밀번호가 일치합니다.");
                    break;
                } else {
                    System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.");
                }
            } else {
                System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.");
            }
        }

        sc.close();
    }
}