import model.Pessoa;

public class App {
    public static void main(String[] args) throws Exception {
        //aqui eu executo as ações
        //vamos instanciar(criar um obj) um objeto da classe Pessoa
        Pessoa obj = new Pessoa("123456", "ENZO", 21);

        obj.setIdade(16);

        System.out.println("Nome da Pessoa : " + obj.getNome());
        System.out.println("Idade da Pessoa: "+ obj.getIdade());
    }
}
