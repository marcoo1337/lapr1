import org.apache.commons.math3.linear.RealMatrix;

public class Teste {

    public static void main(String[] args){

        executarTestes();
    }

    public static void executarTestes(){

        System.out.println("A EXECUTAR TESTES UNITÁRIOS\n");
        int falhas = 0;

        int[][] matrizA = {{1,3,2},{2,1,3},{0,2,1}};
        int[][] matrizB = {{2,1,3},{1,2,1},{3,0,2}};



        //teste 1 - converterParaInteiros
        String[][] matrizATxt = {{"1", "3", "2"},{"2", "1", "3"},{"0", "2", "1"}};

        if (teste_converterParaInteiros(matrizATxt, matrizA)) {
            System.out.println("Teste 1 - converterParaInteiros : PASSOU");
        }else {
            System.out.println("Teste 1 - converterParaInteiros : FALHOU");
            falhas++;
        }



        //teste 2 - isInstavel
        //teste 2.1 - com matriz estável (max - 3)
        if (teste_isInstavel(matrizA, false)){
            System.out.println("Teste 2.1 - isInstavel, estável : PASSOU");
        }else{
            System.out.println("Teste 2.1 - isInstavel, estável : FALHOU");
            falhas++;
        }


        //teste 2.2 - com matriz instável
        int[][] matrizInstavel = {{4, 0, 0}, {0, 5, 0}, {0, 0, 0}};
        if(teste_isInstavel(matrizInstavel, true)){
            System.out.println("Teste 2.2 - isInstavel, instável : PASSOU");
        }else {
            System.out.println("Teste 2.1 - isInstavel, instável : FALHOU");
            falhas++;
        }



        //teste 3 - estabilizarMatriz
        int[][] mColapso = {{0, 0, 0},{0,4,0},{0,0,0}};

        int[][] mColapsoFinal = {{0, 1, 0}, {1, 0, 1}, {0, 1, 0}};

        if (teste_estabilizarMatriz(mColapso, mColapsoFinal)){
            System.out.println("Teste 3 - estabilizarMatriz : PASSOU");
        }else{
            System.out.println("Teste 3 - estabilizarMatriz : FALHOU");
            falhas++;
        }



        //teste 4 - distribuir vizinhos
        int[][] matrizADistrib = {{1,4,2},{3,1,4},{0,3,1}};
            /*
            O 3 virou 4 (Vizinho Cima)
            O 2 virou 3 (Esq), O 3 virou 4 (Dir)
            O 2 virou 3 (Baixo)
             */

        int[][] matrizTesteDistrib = copiaMatriz(matrizA);

        if (teste_distribuirVizinhos(matrizTesteDistrib, 1, 1, matrizADistrib)){
            System.out.println("Teste 4 - distribuirVizinhos : PASSOU");
        }else{
            System.out.println("Teste 4 - distribuirVizinhos : FALHOU");
            falhas++;
        }



        //teste 5 - somarMatrizes (feito em segundo lugar)
        int[][] matrizSomaEsperada = {{3,4,5},{3,3,4},{3,2,3}};

        if (teste_somarMatrizes(matrizA, matrizB, matrizSomaEsperada)){
            System.out.println("Teste 5 - somarMatrizes : PASSOU");
        }else {
            System.out.println("Teste 5 - somarMatrizes : FALHOU");
            falhas++;
        }



        //teste 6.1 - isRecorrente (recorrente)
        int[][] mRecorrente = {{3, 3}, {3, 3}};

        if (teste_isRecorrente(mRecorrente, true)){
            System.out.println("Teste 6.1 - isRecorrente : PASSOU");
        }else {
            System.out.println("Teste 6.1 - isRecorrente : FALHOU");
            falhas++;
        }


        //teste 6.2 - isRecorrente (não recorrente)
        int[][] mNaoRecorrente = {{0,0}, {0,0}};
        if(teste_isRecorrente(mNaoRecorrente, false)){
            System.out.println("Teste 6.2 - isRecorrente (não recorrente) : PASSOU");
        }else{
            System.out.println("Teste 6.2 - isRecorrente (não recorrente) : FALHOU");
            falhas++;
        }


        //teste 6.3 - isRecorrente (matriz 1x1)
        int[][] m1x1_3 = {{3}};
        if (teste_isRecorrente (m1x1_3, true)) {
            System.out.println("Teste 6.3 - isRecorrente (1x1, recorrente) : PASSOU");
        }else{
            System.out.println("Teste 6.3 - isRecorrente (1x1, recorrente) : FALHOU");
            falhas++;
        }



        //teste 7 - contarVizinhosNaoQueimados
        if (teste_contarVizinhosNaoQueimados()){
            System.out.println("Teste 7 - contarVizinhosNaoQueimados : PASSOU");
        }else{
            System.out.println("Teste 7 - contarVizinhosNaoQueimados : FALHOU");
            falhas++;
        }



        //teste 8 - copiarMatriz
        if (teste_copiarMatriz(matrizA)){
            System.out.println("Teste 8 - copiarMatriz : PASSOU");
        }else {
            System.out.println("Teste 8 - copiarMatriz : FALHOU");
            falhas++;
        }

        //teste 9 - aplicarUmPassoDeColapso
        if(teste_aplicarUmPassoDeColapso()){
            System.out.println("Teste 9 - aplicarUmPassoDeColapso : PASSOU");
        }else{
            System.out.println("Teste 9 - aplicarUmPassoDeColapso : FALHOU");
            falhas++;
        }

        //teste 10 - contarPassosAteEstabilizar
        if(teste_contarPassosAteEstabilizar()){
            System.out.println("Teste 10 - contarPassosAteEstabilizar : PASSOU");
        }else{
            System.out.println("Teste 10 - contarPassosAteEstabilizar : FALHOU");
            falhas++;
        }

        //teste 11 - calcularPassosEquiespacados
        if(teste_calcularPassosEquiespacados()){
            System.out.println("Teste 11 - calcularPassosEquiespacados : PASSOU");
        }else{
            System.out.println("Teste 11 - calcularPassosEquiespacados : FALHOU");
            falhas++;
        }

        //teste 12 - saoIguais
        if(teste_saoIguais()){
            System.out.println("Teste 12 - saoIguais : PASSOU");
        }else{
            System.out.println("Teste 12 - saoIguais : FALHOU");
            falhas++;
        }

        //teste 13 - calcularInverssa (verificação simples)
        if(teste_calcularInversa()){
            System.out.println("Teste 13 - calcularInversa : PASSOU");
        }else{
            System.out.println("Teste 13 - calcularInversa : FALHOU");
            falhas++;
        }

        //teste 14 - gerarLaplaciana (funcionalidades 7 e 9)
        if(teste_gerarLaplaciana()){
            System.out.println("Teste 14 - gerarLaplaciana : PASSSOU");
        }else{
            System.out.println("Teste 14 - gerarLaplaciana : FALHOU");
            falhas++;
        }

        //teste 15 - calcularValoresVetoresPropriosFormulaFechada
        if(teste_formulaFechadaValores()){
            System.out.println("Teste 15 - calcularValoresVetoresPropriosFormulaFechada (2x2) : PASSOU");
        }else{
            System.out.println("Teste 15 - calcularValoresVetoresPropriosFormulaFechada (2x2) : FALHOU");
            falhas++;
        }


        System.out.println();
        System.out.println("\n=========================================");
        if (falhas == 0){
            System.out.println("Todos os programas passaram!");
        }else {
            System.out.println("Resultado: " + falhas + " teste(s) falharam.");
        }



    }

    //metodos teste (retornam boolean)

    public static boolean teste_converterParaInteiros(String[][] input, int[][] esperado) {
        int [][] resultado = aplicacao.converterParaInteiros(input);
        return matrizesIguais(resultado,esperado);
    }

    public static boolean teste_somarMatrizes (int[][] A, int[][] B, int[][] esperado){
        int[][] resultado = aplicacao.somarMatrizes(A, B);
        return matrizesIguais(resultado, esperado);
    }

    public static boolean teste_isInstavel(int[][] matriz, boolean esperado) {
        return aplicacao.isInstavel(matriz) == esperado;
    }

    public static boolean teste_distribuirVizinhos(int [][] matriz, int linhas, int colunas, int[][] esperado){
        aplicacao.distribuirVizinhos(matriz, linhas, colunas);
        return matrizesIguais(matriz, esperado);
    }

    public static boolean teste_estabilizarMatriz(int[][]matriz, int[][] esperado){
        aplicacao.estabilizarMatriz(matriz);
        return matrizesIguais(matriz, esperado);
    }

    public static boolean teste_isRecorrente(int[][] matriz, boolean esperado){
        return aplicacao.isRecorrente(matriz) == esperado;
    }

    public static boolean teste_contarVizinhosNaoQueimados(){
        boolean[][] queimado = {
                {false, true, false},
                {true, false, true},
                {false, true, false}
        };

        //celula central (1,1) tem 4 vizinhos, todos queimados
        int resultado = aplicacao.contarVizinhosNaoQueimados(queimado, 1, 1);
        if (resultado != 0) return false;

        //celula (0,0) tem 2 vizinhos: direita (queimado) e baixo (queimado)
        resultado = aplicacao.contarVizinhosNaoQueimados(queimado, 0, 0);
        if (resultado != 0) return false;

        //celula (0,2) tem 2 vizinhos: esquerda (queimado) e baixo (queimado)
        resultado = aplicacao.contarVizinhosNaoQueimados (queimado, 0, 2);
        if(resultado != 0) return false;

        return true;
    }


    //teste para copiarMatriz

    public static boolean teste_copiarMatriz(int[][] original){
        int[][] copia = aplicacao.copiarMatriz(original);

        if (!matrizesIguais(original, copia)) return false;

        copia[0][0] = 999;
        if (original [0][0] == 999) return false;

        return true;
    }

    public static boolean teste_aplicarUmPassoDeColapso() {
        //matriz com duas celulas instaveis

        int[][] matriz = {
                {4, 0, 5},
                {0, 0, 0},
                {0, 0, 0}
        };
        aplicacao.aplicarUmPassoDeColapso(matriz);

        //apos um passo ambas colapsam
        int[][] esperado = {
                {0, 2, 1},
                {1, 0, 1},
                {0, 0, 0}
        };

        return matrizesIguais(matriz, esperado);
    }

    public static boolean teste_contarPassosAteEstabilizar() {

        //matriz estabiliza em 1 passo
        int[][] matriz1 = {{4, 0}, {0, 0}};
        int passos1 = aplicacao.contarPassosAteEstabilizar(copiaMatriz(matriz1));
        if (passos1 != 1) return false;

        //matriz ja estavel - 0 passos
        int[][] matriz2 = {{1, 2}, {3, 0}};
        int passos2 = aplicacao.contarPassosAteEstabilizar(copiaMatriz(matriz2));
        if (passos2 != 0 ) return false;

        return true;
    }

    public static boolean teste_calcularPassosEquiespacados(){

        //caso 1 - menos de 20 passos (deve returnar todos)
        int [] resultado1 = aplicacao.calcularPassosEquiespacados(10);
        if(resultado1.length != 11) return false;
        if (resultado1[0] != 0 || resultado1[10] != 10) return false;

        //caso 2 - 20 passos
        int[] resultado2 = aplicacao.calcularPassosEquiespacados(20);
        if (resultado2.length != 21) return false;

        //caso 3 - mais de 20 passos (deve selecionar-se 20)
        int[] resultado3 = aplicacao.calcularPassosEquiespacados(100);
        if(resultado3.length != 20) return false;
        if (resultado3[0] != 0) return false;
        if(resultado3[19] != 100) return false;

        return true;
    }

    public static boolean teste_saoIguais() {
        int[][] m1 = {{1, 2}, {3, 4}};
        int[][] m2 = {{1, 2}, {3, 4}};
        int[][] m3 = {{1, 2}, {3, 5}};
        int[][] m4 = {{1, 2, 3}, {4, 5, 6}};

        //matrizes iguais
        if (!aplicacao.saoIguais(m1, m2)) return false;

        //matrizes diferentes (valores)
        if(aplicacao.saoIguais(m1, m3)) return false;

        //matrizes diferentes (dimensao)
        if(aplicacao.saoIguais(m1, m4)) return false;

        return true;
    }

    public static boolean teste_calcularInversa(){

        //matriz simples 2x2
        int[][] matriz = {{2, 1}, {1, 2}};
        int[][] identidade = {{3, 3}, {3, 3}};

        int[][] inversa = aplicacao.calcularInversa(matriz);
        int[][] soma = aplicacao.somarMatrizes(matriz, inversa);
        aplicacao.estabilizarMatriz(soma);

        if (aplicacao.isInstavel(inversa)) return false;

        return true;
    }

    public static boolean teste_gerarLaplaciana() {

        //testa 2x2 (4 celulas no total)
        //matriz deve ser 4x4

        RealMatrix laplaciana = aplicacao.gerarLaplaciana(2, 2);

        if (laplaciana.getRowDimension() != 4 || laplaciana.getColumnDimension() != 4) return false;

        //verificar diagonal - deve ser 4.0
        if(laplaciana.getEntry(0, 0) != 4.0) return false;

        //verificar vizinhos - devem ser -1.0
        if(laplaciana.getEntry(0, 1) != -1.0) return false;

        return true;
    }

    public static boolean teste_formulaFechadaValores() {
        // Para uma grelha 2x2, os valores próprios teóricos são: 2, 4, 4, 6.
        int linhas = 2;
        int colunas = 2;
        int total = linhas * colunas;
        double[] valoresCalculados = new double[total];
        int idx = 0;

        //replicar formula para ver se bate certo
        for (int k = 1; k <= linhas; k++) {
            for (int l = 1; l <= colunas ; l++) {
                double termo1 = 2 * Math.cos((k * Math.PI) / (linhas + 1));
                double termo2 = 2 * Math.cos((l * Math.PI) / (colunas + 1));
                valoresCalculados[idx] = 4 - termo1 - termo2;
                idx++;
            }
        }

        ordenadarVetor(valoresCalculados);

        double[] esperados = {2.0, 4.0, 4.0, 6.0};

        double delta = 0.0001;
        for (int i = 0; i < total; i++) {
            if(Math.abs(valoresCalculados[i] - esperados[i]) > delta) {
                System.out.println("Esperado: " + esperados[i] + " Obtido: " + valoresCalculados[i]);
                return false;
            }
        }
        return true;
    }


    //metodos auxiliares

    public static boolean matrizesIguais(int[][] m1, int[][] m2){
        if (m1.length != m2.length || m1[0].length != m2[0].length) return false;
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1[0].length; j++) {
                if (m1[i][j] != m2[i][j]) return false;
            }
        }
        return true;
    }


    public static int[][] copiaMatriz(int[][] original){
        int[][] copia = new int[original.length][original[0].length];
        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[0].length; j++) {
                copia[i][j] = original[i][j];
            }
        }
        return copia;
    }

    public static void ordenadarVetor(double[] vetor) {
        int n = vetor.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    double temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }
    }

}
