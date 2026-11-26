import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int count = 0;
    while (true) {
      System.out.println("명령어를 입력하세요.");
      String write = sc.nextLine();
      String 제목 = "";
      String 내용 = "";
      if (write.equals("article write")) {
        String in = sc.nextLine();
        System.out.println("제목을 입력하시오.");
        sc.nextLine();
        System.out.println("내용을 입력하시오.");
        sc.nextLine();
        count++;
        System.out.println(count + "번 글이 작성 되었습니다.");

      } else if (write.equals("exit")) {
        break;
      } else if (write.equals("article list")) {
        List article = new ArrayList();
        String list = sc.nextLine();
        article.add(list.equals(제목));
        article.add(list.equals(내용));
        article.add(count);
        System.out.println("번호 / 제목 / 내용");
        System.out.print(count,제목,내용);
        System.out.println(제목);
        System.out.println(내용);


      }
    }
  }
}
