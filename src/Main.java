//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    //aventureiro("Vinicius", 1);
        
        aventureiro heroi = new aventureiro("vinicius");
    heroi.setNivel(10);
    System.out.println("o aventureiro" + heroi.getNome() + "esta no nível" + heroi.getNivel());

    }
}