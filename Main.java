public class Main {
 public static void main(String[] args) {
 // Criando objeto Carro
 Carro carro = new Carro();
 carro.marca = "Toyota";
 carro.modelo = "Corolla";
 carro.setAno(2020);
 carro.numeroPortas = 4;

 // Criando objeto Moto
 Moto moto = new Moto();
 moto.marca = "Honda";
 moto.modelo = "CG 160";
 moto.setAno(2022);
 moto.setCilindrada(160);

 // Exibindo informações
 System.out.println(carro.informacoesVeiculo());
 System.out.println(moto.informacoesVeiculo());
 }
}