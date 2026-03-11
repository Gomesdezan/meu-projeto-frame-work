package br.com.unipar.frameworks.command;

import br.unipar.frameworks.miniframework.CommandHandler;
import br.unipar.frameworks.miniframework.Request;
import br.unipar.frameworks.miniframework.Response;

import java.util.Random;

public class GerarSenha implements CommandHandler {

    @Override
    public Response handle(Request request) {
        if (request.getArgs().isEmpty()) {
            return Response.badRequest("uso deve ser: random quantidade");
        }

        try {

            int quantidade = Integer.parseInt(request.getArgs().get(0));

            Random random = new Random();
            StringBuilder numeros = new StringBuilder();

            for (int i = 0; i < quantidade; i++) {
                int numero = random.nextInt(10);
                numeros.append(numero);
            }

            return Response.ok("Números gerados: " + numeros);

        } catch (NumberFormatException e) {
            return Response.badRequest("o argumento deve ser um número válido");
        }
    }
}
