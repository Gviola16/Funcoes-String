import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String a ,b ;
        System.out.println("Digite um texto para a:");
        a = teclado.nextLine();
        System.out.println("Digite um texto para b:");
        b = teclado.nextLine();

        char[] auxa = a.toCharArray();
        char[] auxb = b.toCharArray();
        char[] asemvg = new char[auxa.length];
        char[] asemrpt = new char[auxa.length];
        char[] asovogal = new char[auxa.length];
        int cont=0, indice=0, indice1=0, maior=0, indice2=0, indice3=0, cont3=0, menor=0;
        //botar a maior como tamanho da cadeia que ira pegar as letras em comum das strings:
        if (auxa.length < auxb.length) {
            maior = auxb.length;
        }
        else{
            maior = auxa.length;
        }
        //pegando o menor valor tambem:
        if (auxa.length > auxb.length) {
            menor = auxb.length;
        }
        else{
            menor = auxa.length;
        }
        char[] aebcomum = new char[maior];
        for(int i = 0 ; i < auxa.length ; i++){
            //Contado as vogais e criando string a sem vogais:
            if(auxa[i] == 'a' || auxa[i] == 'e' || auxa[i] == 'i' || auxa[i] == 'o' || auxa[i] == 'u'){
                cont++;
                //aproveitando que estou percorrendo 'a' e criando o vetor com as vogais sem repeticao:
                cont3=0;
                for(int j = 0 ; j < asovogal.length ; j++) {
                    if (asovogal[j] == auxa[i]) {
                        cont3++;
                    }
                }
                if (cont3 ==0 ){
                    asovogal[indice3] = auxa[i];
                    indice3++;
                }
            }
            else{
                asemvg[indice] =  auxa[i];
                indice++;
            }
            //String a sem repetições:
            int cont1 =0;
            for(int j = 0 ; j < asemrpt.length ; j++){
                if(asemrpt[j] != auxa[i]){
                    cont1++;
                }
                else{
                    break;
                }
                if (cont1 == asemrpt.length){
                    asemrpt[indice1] =  auxa[i];
                    indice1++;
                }
            }
        }
        //String com letras em comum entra a e b:
        for(int i = 0; i < auxa.length; i++) {
            for(int j = 0; j < auxb.length; j++) {
                if (auxa[i] == auxb[j]) {
                    boolean jaExiste = false;

                    for(int k = 0; k < indice2; k++) {
                        if (aebcomum[k] == auxa[i]) {
                            jaExiste = true;
                            break;
                        }
                    }
                    if (!jaExiste) {
                        aebcomum[indice2] = auxa[i];
                        indice2++;
                    }
                    break;
                }
            }
        }


        //Transformando os resultados em string:
        String aSemVogais = new String(asemvg, 0, indice);
        String aSemRepetir = new String(asemrpt, 0, indice1);
        String aebEmComum = new String(aebcomum, 0, indice2);
        String aSoVogais = new String(asovogal, 0, indice3);

        //Printando so resultados:
        System.out.printf("A = %s; \nB = %s; \n'A' sem vogais = %s; \nQuantidade de vogais em 'A' = %d; \n" +
                "'A' sem repetir letras = %s; \nLetras em comum entre 'A' e 'B'= %s; \nApenas as vogais de 'A': %s."
                ,a,b,aSemVogais,cont,aSemRepetir,aebEmComum, aSoVogais);


    }
}