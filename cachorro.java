public class cachorro extends animal {
 private String Pelagem;
 private int Patas;


 public cachorro(String Nome,String Especie, int idade, String Pelagem, int Patas)
 Super(Nome, Especie, Idade);
 this.Pelagem = Pelagem;
 this.Patas = Patas; 


  @override 
  public void exibirInformacoes () {
     System.out.println("====CACHORRO====");
     System.out.println("Nome:"+Nome);
     System.out.println("Especie:"+ Especie);
     System.out.println.("Idade:"+Idade);
     Sytem.out.println.("Tipo de Pelagem:"+ Pelagem);
     System.out,println.("Quantidade de patas:"+patas);