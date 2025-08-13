package brcomgabrieljn.dominio;

public class Main {
    public static void main(String[] args) {
        try {
            // Carregar a classe Carro dinamicamente
            Class<?> clazz = Class.forName("Carro");

            // Verificar se a classe tem a annotation @Tabela
            if (clazz.isAnnotationPresent(Tabela.class)) {
                // Obter a annotation
                Tabela tabela = clazz.getAnnotation(Tabela.class);

                // Imprimir o nome da tabela no console
                System.out.println("Nome da tabela: " + tabela.nome());
            } else {
                System.out.println("A classe não possui a annotation @Tabela.");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Classe não encontrada: " + e.getMessage());
        }
    }
}

