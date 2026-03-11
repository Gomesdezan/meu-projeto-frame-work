import br.com.unipar.frameworks.command.GerarSenha;
import br.com.unipar.frameworks.command.HelloCommand;
import br.com.unipar.frameworks.command.SomaComand;
import br.unipar.frameworks.miniframework.Dispacher;
import br.unipar.frameworks.miniframework.Request;
import br.unipar.frameworks.miniframework.Response;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Dispacher dispacher = new Dispacher();
        dispacher.registerCommand("hello", new HelloCommand());
        dispacher.registerCommand("soma", new SomaComand());
        dispacher.registerCommand("gerarsenha", new GerarSenha());

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Dispacher");

        while (true) {
            System.out.println("> ");;
            String input = scanner.nextLine();

            if ("sair".equals(input)) {
                System.out.println("Encerrando aplicação");
                break;
            }

            Request request = Request.fromInput(input);
            Response responde = dispacher.dispatch(request);

            System.out.println("Responde : " + responde);
        }
    }
}