import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import org.apache.commons.math3.linear.EigenDecomposition;
import org.apache.commons.math3.linear.MatrixUtils;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.LUDecomposition;


public class aplicacao {
    public static final int NUMERO_CRITICO = 4;
    public static final int MAX_IMAGENS = 20;
    public static int[][][] conjuntoRecorrentes;
    public static int totalRecorrentes = 0;
    public static String CAMINHO_INPUT_ENTRADA = "Input/Matriz.csv";
    public static String CAMINHO_INPUT_A = "Input/matrizA.csv";
    public static String CAMINHO_INPUT_B = "Input/matrizB.csv";
    public static String CAMINHO_INPUT_IDENTIDADE = "Input/matrizIdentidade.csv";
    public static String CAMINHO_OUTPUT_CSV = "Output/matrizResultado.csv";
    public static String CAMINHO_OUTPUT_LOG = "Output/resultado.txt";
    public static int DIMENSAO_ARG = -1;
    public static boolean MODO_NAO_INTERATIVO_ATIVO = false;

    public static void main(String[] args) throws FileNotFoundException {

        // Se houver argumentos (ex: -f 2 -a ficheiro.csv), ativa o Modo Não Interativo
        if (args.length > 0) {
            modoNaoInterativo(args);
        } else {
            // Se não houver argumentos, ativa o Modo Interativo (Menu)
            modoInterativo();
        }
    }

    public static void modoInterativo() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int[][] matrizAtual = null;
        int escolha;
        do {
            System.out.println("\n====== Modelação de Balanceamento de Carga (Sandpiles) ======");
            System.out.println("1 - Carregar matriz do ficheiro CSV e mostrar o ficheiro");
            System.out.println("2 - Estabilizar matriz se necessário e guardar em CSV");
            System.out.println("3 - Somar duas matrizes e gerar imagens da avalanche");
            System.out.println("4 - Testar se uma matriz estável é recorrente (Dhar's Burning)");
            System.out.println("5 - Verificar Elemento Neutro (Identidade)");
            System.out.println("6 - Contar Recorrentes (Sem Laplaciano)");
            System.out.println("7 - Contar Recorrentes (Com Laplaciano)");
            System.out.println("8 - Calcular Inversa de uma Matriz (Versão Simplificada)");
            System.out.println("9 - Calcular Valores e Vetores Próprios de uma Matriz Laplaciana reduzida");
            System.out.println("10 - Utilizar a Fórmula Fechada para calcular os vetores e os valores próprios da Matriz Laplaciana reduzida");
            System.out.println("0 - Sair ");
            System.out.print("Escolha uma opção: ");
            escolha = sc.nextInt();
            System.out.println();
            switch (escolha) {
                case 1:
                    executarOpcao1();
                    break;
                case 2:
                    executarOpcao2();
                    break;
                case 3:
                    executarOpcao3();
                    break;
                case 4:
                    executarOpcao4();
                    break;
                case 5:
                    executarOpcao5();
                    break;
                case 6:
                    executarOpcao6();
                    break;
                case 7:
                    executarOpcao7();
                    break;
                case 8:
                    executarOpcao8();
                    break;
                case 9:
                    executarOpcao9();
                    break;
                case 10:
                    executarOpcao10();
                    break;
               case 0:
                    System.out.println("A sair do programa. Obrigado por utilizar!");
                    break;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
            }
        } while (escolha != 0);
    }


    public static void modoNaoInterativo(String[] args) throws FileNotFoundException {
        MODO_NAO_INTERATIVO_ATIVO = true;
        int funcionalidade = 0;
        // 1. Percorrer o array de argumentos um a um
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-f")) {
                // Se encontrámos "-f", o valor está na posição seguinte (i + 1)
                // O if verifica se existe posição seguinte para não dar erro
                if (i + 1 < args.length) {
                    funcionalidade = Integer.parseInt(args[i + 1]);
                }
            }
            // Verifica a flag "-a" (Ficheiro de Input Principal)
            if (args[i].equals("-a")) {
                if (i + 1 < args.length) {
                    CAMINHO_INPUT_ENTRADA = args[i + 1];
                    CAMINHO_INPUT_A = args[i + 1]; // Atualizamos também o A
                }
            }
            // Verifica a flag "-b" (Ficheiro Secundário - usado na op. 3)
            if (args[i].equals("-b")) {
                if (i + 1 < args.length) {
                    CAMINHO_INPUT_B = args[i + 1];
                }
            }
            // Verifica a flag "-o" (Ficheiro onde vamos escrever o texto de saída)
            if (args[i].equals("-o")) {
                if (i + 1 < args.length) {
                    CAMINHO_OUTPUT_LOG = args[i + 1];
                }
            }
            if (args[i].equals("-d") && i + 1 < args.length) {
                int valor = Integer.parseInt(args[i + 1]);
                if (valor > 1000){
                    System.out.println("Dimensão inválida fornecida no argumento -d. Deve ser entre 1 e 1000.");
                    System.exit(1);
                }
                DIMENSAO_ARG = valor;

            }
        }
        if (funcionalidade == 5){
            CAMINHO_INPUT_IDENTIDADE = CAMINHO_INPUT_ENTRADA;
        }
        if (funcionalidade == 8){
            CAMINHO_INPUT_IDENTIDADE = CAMINHO_INPUT_B;
        }

        // 2. Configurar a saída para Ficheiro (Requisito do Enunciado)
        // Como o enunciado pede para guardar num ficheiro o que apareceria na consola,
        // usamos o System.setOut. Isto redireciona todos os "System.out.println" para o ficheiro.
        File ficheiroTexto = new File(CAMINHO_OUTPUT_LOG);
        System.setOut(new java.io.PrintStream(ficheiroTexto));

        // 3. Executar a funcionalidade escolhida
        System.out.println("--- Modo Não Interativo ---");
        System.out.println("A executar funcionalidade: " + funcionalidade);

        if (funcionalidade == 1) {
            executarOpcao1();
        } else if (funcionalidade == 2) {
            executarOpcao2();
        } else if (funcionalidade == 3) {
            executarOpcao3();
        } else if (funcionalidade == 4) {
            executarOpcao4();
        } else if (funcionalidade == 5) {
            executarOpcao5();
        } else if (funcionalidade == 6) {
            executarOpcao6();
        } else if (funcionalidade == 7) {
            executarOpcao7();
        } else if (funcionalidade == 8) {
            executarOpcao8();
        } else if (funcionalidade == 9){
            executarOpcao9();
        }else if (funcionalidade == 10){
            executarOpcao10();
        }
        else {
            System.out.println("Funcionalidade não reconhecida: " + funcionalidade);
        }
    }


    // MÉTODOS DE ORGANIZAÇÃO (OPÇÕES DO MENU)

    // * Funcionalidade 1: Carregar e Mostrar
    public static void executarOpcao1() throws FileNotFoundException {
        System.out.println("--- Executar Opção 1 ---");
        int[][] matrizInput = converterParaInteiros(leituraCSV(CAMINHO_INPUT_ENTRADA));
        System.out.println("Matriz carregada do ficheiro " + CAMINHO_INPUT_ENTRADA + ":");
        imprimirMatriz(matrizInput);
    }

    // * Funcionalidade 2: Estabilizar e Guardar
    public static void executarOpcao2() throws FileNotFoundException {
        System.out.println("--- Executar Opção 2 ---");
        System.out.println("--- A carregar matriz de: " + CAMINHO_INPUT_ENTRADA + " ---");
        int[][] matriz = converterParaInteiros(leituraCSV(CAMINHO_INPUT_ENTRADA));

        System.out.println("\nMatriz Original (Carregada):");
        imprimirMatriz(matriz);

        //  Verificar Estabilidade e Estabilizar
        if (isInstavel(matriz)) {
            System.out.println("\n[!] A matriz está instável. A iniciar estabilização...");
            estabilizarMatriz(matriz);
            System.out.println("Estabilização concluída.");
        } else {
            System.out.println("\n[i] A matriz já se encontra estável. Nenhuma alteração feita.");
        }
        // Mostrar Matriz Final
        System.out.println("\nMatriz Final (Estabilizada):");
        imprimirMatriz(matriz);

        // Guardar em CSV
        System.out.println("\nA guardar o resultado em: " + CAMINHO_OUTPUT_CSV);
        GuardarMatrizCSV(matriz, CAMINHO_OUTPUT_CSV);
        System.out.println("Ficheiro guardado com sucesso!");
    }

    // * Funcionalidade 3:
    public static void executarOpcao3() throws FileNotFoundException {
        // Usa as variáveis globais (que podem ter sido alteradas pelo modo Não Interativo)
        System.out.println("--- Executar Opção 3 ---");
        System.out.println("Input A: " + CAMINHO_INPUT_A);
        System.out.println("Input B: " + CAMINHO_INPUT_B);
        // 1. Carregar Matrizes
        int[][] matA = converterParaInteiros(leituraCSV(CAMINHO_INPUT_A));
        int[][] matB = converterParaInteiros(leituraCSV(CAMINHO_INPUT_B));
        // 2. Somar (A + B)
        int[][] matrizSoma = somarMatrizes(matA, matB);
        System.out.println("Matrizes somadas. A calcular duração da avalanche...");
        // Contar os passos até estabilizar
        int [][] copia = copiarMatriz(matrizSoma);
        int totalPassos = contarPassosAteEstabilizar(copia);
        System.out.println("Avalanche concluída em " + totalPassos + " passos.");
        // 3. Calcular o Intervalo (20 imagens equiespaçadas)
        int [] passosParaGravar = calcularPassosEquiespacados(totalPassos);
        // 4. Gerar e Guardar as Imagens
        estabilizarEGuardarImagens(matrizSoma, passosParaGravar);
        System.out.println("Imagens geradas e guardadas na pasta Output");
    }

    // Funcionalidade 4: Testar se uma matriz estável é recorrente utilizando o algoritmo de Dhar's Burning
    public static void executarOpcao4() throws FileNotFoundException {
        System.out.println("--- Executar Opção 4 ---");
        System.out.println("A carregar matriz de: " + CAMINHO_INPUT_ENTRADA);
        int [][] matriz = converterParaInteiros(leituraCSV(CAMINHO_INPUT_ENTRADA));
        // Verificar se a matriz é estável
        if (isInstavel(matriz)) {
            System.out.println("A matriz carregada não é estável!");
            System.out.println("Por favor, forneça uma matriz estável.");
            return;
        }

        System.out.println("Matriz é estável. A aplicar algoritmo de Dhar...");
        // Aplicar o algoritmo de Dhar's Burning na matriz estável
        boolean recorrente= isRecorrente(matriz);
        if (recorrente) {
            System.out.println("A matriz é recorrente.");
        } else {
            System.out.println("A matriz não é recorrente.");
        }
    }
    public static void executarOpcao5() throws FileNotFoundException {
        System.out.println("--- Executar Opção 5 ---");
        System.out.println("A carregar matriz candidata de: " + CAMINHO_INPUT_IDENTIDADE);
        // 1. Carregar a matriz usando a constante
        int[][] matrizE = converterParaInteiros(leituraCSV(CAMINHO_INPUT_IDENTIDADE));
        // 2. Verificar se a leitura foi bem sucedida (tamanho > 0)
        if (matrizE.length > 0) {
            // Chama a lógica matemática complexa
            verificarElementoNeutro(matrizE);
        } else {
            System.out.println("Erro: O ficheiro " + CAMINHO_INPUT_IDENTIDADE + " está vazio, não existe ou tem formato inválido.");
        }
    }
    public static void executarOpcao6() {
        System.out.println("--- Executar Opção 6 ---");
        // Chama o metodo auxiliar para ler dimensões com validação
        int[] dims = lerDimensoesComValidacao();
        int l = dims[0];
        int c = dims[1];

        calcularRecorrentesSemLaplaciano(l, c);
    }
    // Funcionalidade 7: Contar Recorrentes usando o Laplaciano (Matemática)
    public static void executarOpcao7() {
        System.out.println("--- Executar Opção 7 ---");

        int[] dims = lerDimensoesComValidacao();
        calcularRecorrentesLaplaciano(dims[0], dims[1]);
    }

    // Funcionalidade 8: Calcular a Inversa (Versão Simplificada)
    public static void executarOpcao8() throws FileNotFoundException {
        System.out.println("--- Executar Opção 8: Calcular Inversa ---");

        // 1. Carregar Matrizes
        System.out.println("A carregar Matriz A de: " + CAMINHO_INPUT_A);
        int[][] matrizA = converterParaInteiros(leituraCSV(CAMINHO_INPUT_A));

        System.out.println("A carregar Matriz Identidade (E) de: " + CAMINHO_INPUT_IDENTIDADE);
        int[][] matrizE = converterParaInteiros(leituraCSV(CAMINHO_INPUT_IDENTIDADE));

        //  VALIDAÇÃO DE RECORRÊNCIA
        System.out.println("A verificar se as matrizes são recorrentes...");

        if (isInstavel(matrizA)) estabilizarMatriz(matrizA);
        if (!isRecorrente(matrizA)) {
            System.out.println("[ERRO] A Matriz A não é recorrente! Não é possível calcular a inversa.");
            return;
        }
        if (isInstavel(matrizE)) estabilizarMatriz(matrizE);
        if (!isRecorrente(matrizE)) {
            System.out.println("[ERRO] A Matriz E fornecida não é recorrente! Insira uma nova Matriz E.");
            return;
        }
        System.out.println("Ambas as matrizes são recorrentes.");
        // Inicio do cálculo da inversa
        System.out.println("A calcular a matriz inversa de A");
        int [][] inversa = calcularInversa(matrizA);
        if (provarInversa(matrizA, inversa, matrizE)) {
            System.out.println("Inversa calculada e validada.");
            GuardarMatrizCSV(inversa, "Output/matrizInversa.csv");
            System.out.println("Matriz inversa guardada em Output/matrizInversa.csv");
        } else {
            System.out.println("Falha ao calcular a inversa.");
        }

    }

    public static void executarOpcao9() {
        System.out.println("--- Executar Opção 9 ---");

        int[] dims = lerDimensoesComValidacao();
        calcularValoresVetoresPropriosNumerico(dims[0], dims[1]);
    }

    public static void executarOpcao10() {
        System.out.println("--- Executar Opção 10 ---");

        int[] dims = lerDimensoesComValidacao();
        calcularValoresVetoresPropriosFormulaFechada(dims[0], dims[1]);
    }


    // --- MÉTODOS AUXILIARES (IO e Conversão) ---

    // Métod auxiliar para ler dimensões (respeita o argumento -d e valida input)

    public static int[] lerDimensoesComValidacao() {
        int linhas, colunas;

        // CASO 1: Veio argumento -d válido
        if (DIMENSAO_ARG != -1) {
            linhas = DIMENSAO_ARG;
            colunas = DIMENSAO_ARG;
            System.out.println("Dimensão definida através do argumento: " + linhas + "x" + colunas);
            return new int[]{linhas, colunas};
        }

        //  Estamos em Modo Não Interativo MAS não veio o -d
        // Isto impede que o programa abra o Scanner e bloqueie
        if (MODO_NAO_INTERATIVO_ATIVO) {
            System.out.println("Modo Não Interativo: Argumento '-d' é obrigatório para esta opção.");
            System.exit(1); // Fecha o programa
        }

        // Modo Interativo (Scanner)
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Introduza o número de linhas (máx 1000): ");
            while (!sc.hasNextInt()) sc.next(); // Limpa input inválido (por exemplo, letras e assim)
            linhas = sc.nextInt();
            if (linhas <= 0 || linhas > 1000) {
                System.out.println("Número inválido. Entre 1 e 1000.");
            }
        } while (linhas <= 0 || linhas > 1000);

        do {
            System.out.print("Introduza o número de colunas (máx 1000): ");
            while (!sc.hasNextInt()) sc.next();
            colunas = sc.nextInt();
            if (colunas <= 0 || colunas > 1000) {
                System.out.println("Número inválido. Entre 1 e 1000.");
            }
        } while (colunas <= 0 || colunas > 1000);

        return new int[]{linhas, colunas};
    }

    public static String[][] leituraCSV(String nomeFicheiro) throws FileNotFoundException {
        Scanner scannerContar = new Scanner(new File(nomeFicheiro));
        int linhas = 0;
        int colunas = 0;

        while (scannerContar.hasNextLine()) {
            String linha = scannerContar.nextLine();
            if (linhas == 0) {
                String[] partes = linha.split(",");
                colunas = partes.length;
            }
            linhas++;
        }
        scannerContar.close();

        String[][] matriz = new String[linhas][colunas];

        Scanner scannerLer = new Scanner(new File(nomeFicheiro));
        int i = 0;

        while (scannerLer.hasNextLine()) {
            String linha = scannerLer.nextLine();
            String[] valores = linha.split(",");

            for (int j = 0; j < colunas; j++) {
                matriz[i][j] = valores[j].trim();
            }
            i++;
        }
        scannerLer.close();

        return matriz;
    }


    public static int[][] converterParaInteiros(String[][] matrizTexto) {
        int linhas = matrizTexto.length;
        int colunas = matrizTexto[0].length;
        int[][] matrizNumeros = new int[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {

                matrizNumeros[i][j] = Integer.parseInt(matrizTexto[i][j].trim());
            }
        }
        return matrizNumeros;
    }

    public static boolean isInstavel(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                if (matriz[i][j] >= NUMERO_CRITICO) {
                    return true;
                }
            }
        }
        return false;
    }


    public static void estabilizarMatriz(int[][] matriz) {
        while (isInstavel(matriz)) {
            aplicarUmPassoDeColapso(matriz);
        }
    }

    public static void GuardarMatrizCSV(int[][] matriz, String nomeFicheiro) throws FileNotFoundException {
        java.io.PrintWriter escrita = new java.io.PrintWriter(nomeFicheiro);
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                escrita.print(matriz[i][j]);
                if (j < matriz[0].length - 1) {
                    escrita.print(",");
                }
            }
            escrita.println();
        }
        escrita.close();

    }

    public static void distribuirVizinhos(int[][] matriz, int i, int j) {
        int linhas = matriz.length;
        int colunas = matriz[0].length;


        if (i - 1 >= 0) matriz[i - 1][j]++;
        if (i + 1 < linhas) matriz[i + 1][j]++;
        if (j - 1 >= 0) matriz[i][j - 1]++;
        if (j + 1 < colunas) matriz[i][j + 1]++;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static int[][] somarMatrizes(int[][] matrizA, int[][] matrizB) {
        int linhas = matrizA.length;
        int colunas = matrizA[0].length;

        int[][] resultado = new int[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {

                resultado[i][j] = (matrizA[i][j] + matrizB[i][j]);
            }
        }
        return resultado;
    }


    // Métodos NECESSÁRIOS PARA A FUNCIONALIDADE 3

    public static int contarPassosAteEstabilizar(int[][] matriz) {
        int passos = 0;
        while (isInstavel(matriz)) {
            aplicarUmPassoDeColapso(matriz);
            passos++;
        }
        return passos;
    }
    public static int[] calcularPassosEquiespacados(int totalPassos) {
        // Se a avalanche for curta (<= 20 passos), gravamos tudo.
        if (totalPassos <= MAX_IMAGENS) {
            int[] indices = new int[totalPassos + 1]; // +1 para incluir o passo 0
            for (int i = 0; i <= totalPassos; i++) {
                indices[i] = i;
            }
            return indices;
        }

        // Se for longa, escolhemos apenas 20 momentos espalhados uniformemente
        int[] indices = new int[MAX_IMAGENS];
        double intervalo = (double) totalPassos / (MAX_IMAGENS - 1);

        for (int i = 0; i < MAX_IMAGENS; i++) {
            int passoAlvo = (int) Math.round(i * intervalo);
            // Pequena segurança para não pedir um passo que não existe
            if (passoAlvo > totalPassos) passoAlvo = totalPassos;
            indices[i] = passoAlvo;
        }
        return indices;
    }

    public static void estabilizarEGuardarImagens(int [][] matriz,int[]passosAlvo ) {
        int passoAtual = 0;
        int indiceAlvoAtual = 0; // Controla qual será o próximo passo a guardar
        // Verifica se temos de tirar foto ao estado inicial (Passo 0)
        if (indiceAlvoAtual < passosAlvo.length && passosAlvo[indiceAlvoAtual] == 0) {
            gravarImagemJPG(matriz, 0);
            indiceAlvoAtual++;
        }
        // Continua até estabilizar
        while (isInstavel(matriz)) {
            aplicarUmPassoDeColapso(matriz);
            passoAtual++;
            // Verifica se este passo é um dos que queremos guardar
            if (indiceAlvoAtual < passosAlvo.length && passosAlvo[indiceAlvoAtual] == passoAtual) {
                gravarImagemJPG(matriz, passoAtual);
                indiceAlvoAtual++;
            }
        }
    }


    public static int[][] copiarMatriz(int[][] matriz) {
        int linhas = matriz.length;
        int colunas = matriz[0].length;
        int[][] copia = new int[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                copia[i][j] = matriz[i][j];
            }
        }
        return copia;
    }
    public static void aplicarUmPassoDeColapso(int[][] matriz) {
        int linhas = matriz.length;
        int colunas = matriz[0].length;

        // Percorre a matriz à procura de células instáveis
        for(int i=0; i<linhas; i++) {
            for(int j=0; j<colunas; j++) {
                if(matriz[i][j] >= NUMERO_CRITICO) {
                    matriz[i][j] -= NUMERO_CRITICO;
                    distribuirVizinhos(matriz, i, j); // Usa o teu metodo existente
                }
            }
        }
    }
    public static void gravarImagemJPG(int[][] matriz, int passo) {
        String nomeFicheiro = String.format("Output/sandpile_passo_%06d.jpg", passo);
        try {
            // Tenta fazer a operação
            HeatmapImageWriter.writeArrayAsImage(matriz, nomeFicheiro);
        } catch (java.io.IOException e) {
            // se der erro, avisa na consola
            System.out.println("Não foi possível gravar a imagem do passo " + passo);
        }
    }






    // algoritmo de dhars burning - Funcionalidade 4
    public static boolean isRecorrente(int[][] matriz){
        int linhas = matriz.length;
        int colunas = matriz[0].length;

        boolean[][] queimado = new boolean[linhas][colunas];
        boolean houveQueima;
        do {
            houveQueima = false;
            for (int i = 0; i < linhas; i++) {
                for (int j = 0; j < colunas; j++) {
                    if (!queimado[i][j]) {
                        int U = contarVizinhosNaoQueimados(queimado, i, j);
                        if (matriz[i][j] >= U) {
                            queimado[i][j] = true;
                            houveQueima = true;
                        }
                    }
                }
            }
        }while (houveQueima);
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                if (!queimado[i][j]) {
                    return false; // Sobrou alguma coisa -> Falso
                }
            }
        }
      return true; // Tudo queimado -> Verdadeiro

    }

    public static int contarVizinhosNaoQueimados(boolean[][] queimado, int i, int j) {
        int linhas = queimado.length;
        int colunas = queimado[0].length;
        int U = 0;

        // Verificar vizinho superior
        if (i - 1 >= 0 && !queimado[i - 1][j]) {
            U++;
        }
        // Verificar vizinho inferior
        if (i + 1 < linhas && !queimado[i + 1][j]) {
            U++;
        }
        // Verificar vizinho esquerdo
        if (j - 1 >= 0 && !queimado[i][j - 1]) {
            U++;
        }
        // Verificar vizinho direito
        if (j + 1 < colunas && !queimado[i][j + 1]) {
            U++;
        }
        return U;
    }


    //  Verifica se a matriz E atua como elemento neutro - Funcionalidade 5

    public static void verificarElementoNeutro(int[][] matrizE) {
        int linhas = matrizE.length;
        int colunas = matrizE[0].length;

        // Evita explosão combinatória (crescimento exponencial do número de configurações)
        if (linhas * colunas > 9) {
            System.out.println(
                    "Dimensão inválida (" + linhas + "x" + colunas + "): custo computacional excessivo. Use no máximo 3x3."
            );
            return;
        }

        inicializarConjunto(linhas, colunas);

        System.out.println("Gerando o conjunto de matrizes recorrentes...");
        gerarMatrizesRecorrentes(new int[linhas][colunas], 0, 0);
        System.out.println("Geração concluída. Total de matrizes em R: " + totalRecorrentes);

        // O elemento neutro deve pertencer ao próprio conjunto R
        if (!isRecorrente(matrizE)) {
            System.out.println(
                    "A matriz E não pertence ao conjunto das recorrentes, logo não pode ser elemento neutro."
            );
            return;
        }

        verificarPropriedadeIdentidade(matrizE);
    }

    /**
     * Pré-aloca o espaço necessário para armazenar
     * todas as configurações possíveis (base 4).
     */
    public static void inicializarConjunto(int linhas, int colunas) {
        int maxCombinacoes = (int) Math.pow(4, linhas * colunas);
        conjuntoRecorrentes = new int[maxCombinacoes][linhas][colunas];
        totalRecorrentes = 0;
    }

    //Gera recursivamente todas as configurações estáveis e armazena apenas as matrizes recorrentes.

    public static void gerarMatrizesRecorrentes(int[][] matriz, int r, int c) {
        int linhas = matriz.length;
        int colunas = matriz[0].length;

        // Caso base: matriz completamente preenchida
        if (r == linhas) {
            if (isRecorrente(matriz)) {
                copiarMatriz(matriz, conjuntoRecorrentes[totalRecorrentes]);
                totalRecorrentes++;
            }
            return;
        }

        // Avança para a próxima posição da matriz
        int proxR = r;
        int proxC = c + 1;
        if (proxC == colunas) {
            proxR = r + 1;
            proxC = 0;
        }

        // Testa todos os valores estáveis possíveis
        for (int valor = 0; valor <= 3; valor++) {
            matriz[r][c] = valor;
            gerarMatrizesRecorrentes(matriz, proxR, proxC);
        }
    }

    //Testa se a propriedade A + E = A é satisfeita para todas as matrizes recorrentes.
    public static void verificarPropriedadeIdentidade(int[][] matrizE) {
        System.out.println("A verificar a propriedade A + E = A...");
        for (int i = 0; i < totalRecorrentes; i++) {
            int[][] matrizA = conjuntoRecorrentes[i];
            int[][] soma = somarMatrizes(matrizA, matrizE);
            estabilizarMatriz(soma);

            if (!saoIguais(soma, matrizA)) {
                System.out.println(
                        "Resultado: E não é elemento neutro (falha na configuração " + i + ")."
                );
                return;
            }
        }
        System.out.println("Resultado: E atua como elemento neutro para todo o conjunto R.");
    }

    // Cópia explícita para evitar compartilhamento de referência* com a matriz temporária usada na recursão.
    public static void copiarMatriz(int[][] origem, int[][] destino) {
        for (int i = 0; i < origem.length; i++) {
            for (int j = 0; j < origem[0].length; j++) {
                destino[i][j] = origem[i][j];
            }
        }
    }

    //Compara duas matrizes elemento a elemento.

    public static boolean saoIguais(int[][] m1, int[][] m2) {
        if (m1.length != m2.length || m1[0].length != m2[0].length) {
            return false;
        }
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1[0].length; j++) {
                if (m1[i][j] != m2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
    // Metodo para a Funcionalidade 6
    public static void calcularRecorrentesSemLaplaciano(int linhas, int colunas) {

        System.out.println("A gerar o conjunto de matrizes recorrentes...");
        inicializarConjunto(linhas, colunas);
        System.out.println("A calcular... (Aguarde)");

        long tempoInicio = System.currentTimeMillis();
        gerarMatrizesRecorrentes(new int[linhas][colunas], 0, 0);
        long tempoFim = System.currentTimeMillis();
        long duracao = tempoFim - tempoInicio;

        System.out.println("Total Recorrentes: " + totalRecorrentes);
        System.out.println("Tempo de cálculo: " + duracao + " ms");
    }

    // Metodo para a Funcionalidade 7
    public static void calcularRecorrentesLaplaciano(int linhas, int colunas) {
        System.out.println("A construir a Matriz Laplaciana e a calcular o determinante...");
        long inicio = System.currentTimeMillis();

        RealMatrix laplaciano = gerarLaplaciana(linhas, colunas);
        double determinante = new LUDecomposition(laplaciano).getDeterminant();

        long fim = System.currentTimeMillis();

        System.out.printf("Total Recorrentes: %.0f\n", determinante);
        System.out.println("Tempo de cálculo: " + (fim - inicio) + " ms");

    }


        //m3todo auxiliar para gerar laplaciana para funcionalidades 7 e 9

    public static RealMatrix gerarLaplaciana(int linhas, int colunas) {

        int totalCelulas = linhas * colunas;
        RealMatrix laplaciano = MatrixUtils.createRealMatrix(totalCelulas, totalCelulas);

            for (int r = 0; r < linhas; r++) {
                for (int c = 0; c < colunas; c++) {
                    int u = r * colunas + c;

                    //diagonal é sempre 4
                    laplaciano.setEntry(u, u, 4.0);

                    //vizinho de cima
                    if (r - 1 >= 0) laplaciano.setEntry(u, (r-1) * colunas + c, -1.0);

                    //vizinho de baixo
                    if (r + 1 < linhas) laplaciano.setEntry(u, (r + 1) * colunas + c, -1.0);

                    //vizinho da esquerda
                    if (c - 1 >= 0) laplaciano.setEntry(u, r * colunas + (c-1), -1.0);

                    //vizinho da direita
                    if (c+1 < colunas) laplaciano.setEntry(u, r* colunas + (c+1), -1.0);
                }
            }
            return laplaciano;
    }
    // Metodo para a Funcionalidade 8
    public static int[][] calcularInversa(int[][] matrizA) {
        int linhas = matrizA.length;
        int colunas = matrizA[0].length;
        int[][] inversa = new int[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                inversa[i][j] = 6 - matrizA[i][j];
            }
        }
        // É essencial estabilizar para transformar na recorrente correta
        estabilizarMatriz(inversa);
        return inversa;
    }
    public static boolean provarInversa(int[][] matrizA, int[][] inversa, int[][] matrizE) {
        int[][] soma = somarMatrizes(matrizA, inversa);
        estabilizarMatriz(soma);
        return saoIguais(soma, matrizE);
    }




    // metodo para a funcionalidade 9

    public static void calcularValoresVetoresPropriosNumerico (int linhas, int colunas) {
        System.out.println("A construir a Matriz Laplaciana...");

        long tempoInicio = System.currentTimeMillis();

        RealMatrix laplaciana = gerarLaplaciana(linhas, colunas);

        System.out.println("Laplaciana construída. A calcular decomposição espectral...");
        EigenDecomposition decomposicao = new EigenDecomposition(laplaciana);
        double[] valoresProprios = decomposicao.getRealEigenvalues();
        RealMatrix vetoresProprios = decomposicao.getV();

        long tempoFim = System.currentTimeMillis();
        long duracao = tempoFim - tempoInicio;

        apresentarResultadosEspectro(linhas, colunas, valoresProprios, vetoresProprios, duracao, "MÉTODO NUMÉRICO");
    }

    public static void apresentarResultadosEspectro(int linhas, int colunas, double[] valores, RealMatrix vetores, long duracao, String nomeMetodo) {
        System.out.println(" ESPECTRO DA LAPLACIANA " + linhas + "x" + colunas);
        System.out.println("  (" + nomeMetodo + ")");

        System.out.println("Valores Próprios:");
        for (int i = 0; i < valores.length; i++) {
            System.out.printf("  λ%d = %.4f%n" , (i + 1), valores[i]);
        }

        int totalCelulas = linhas * colunas;
        if (totalCelulas <= 9){
            System.out.println("Vetores Próprios (como matrizes " + linhas + "x" + colunas + "):");
            System.out.println();

            for (int k = 0; k < valores.length; k++) {
                System.out.printf("--- Vetor v%d (λ = %.4f) ---\n", (k + 1), valores[k]);
                double[] vetor = vetores.getColumn(k);

                apresentarVetorComoMatriz(vetor, linhas, colunas);
                System.out.println();
            }
        }else{
            System.out.println("\n[Vetores próprios omitidos - matriz muito grande]");
        }

        System.out.println("Tempo de cálculo: " + duracao + " ms");
    }

    public static void apresentarVetorComoMatriz(double[] vetor, int linhas, int colunas){

        int index = 0;

        for (int i = 0; i < linhas; i++) {
            System.out.print("   | ");

            for (int j = 0; j < colunas; j++) {
                System.out.printf("%8.3f ", vetor[index]);
                index++;
            }

            System.out.println("|");
        }
    }
    // metodo para a funcionalidade 10
    public static void calcularValoresVetoresPropriosFormulaFechada(int linhas, int colunas){
        System.out.println("A calcular valores e vetores próprios usando fórmula fechada...");

        long tempoInicio = System.currentTimeMillis();

        int totalCelulas = linhas * colunas;
        double[] valoresProprios = new double[totalCelulas];
        RealMatrix vetoresProprios = MatrixUtils.createRealMatrix(totalCelulas, totalCelulas);

        int indice = 0; // variavel que controla a posiçao em que vamos guardar os valores e vetores proprios

        for (int k = 1; k <= linhas; k++){
            for ( int l = 1; l <= colunas; l++) {
                double termo1 = 2 * Math.cos((k * Math.PI) / (linhas + 1));
                double termo2 = 2 * Math.cos((l * Math.PI) / (colunas + 1));
                valoresProprios[indice] = 4 - termo1 - termo2;
                // Calcular o vetor próprio correspondente
                double[] vetorProprio = new double[totalCelulas]; // serve pra guardarmos os valores do vetor proprio
                // Preencher o vetor proprio
                int posVetor = 0;
                for (int i = 1; i <= linhas; i++) {
                    for (int j = 1; j<= colunas; j++ ){
                        double valorI= Math.sin((k * i * Math.PI) / (linhas + 1));
                        double valorJ= Math.sin((l * j * Math.PI) / (colunas + 1));
                        vetorProprio[posVetor] = valorI * valorJ;
                        posVetor++;
                    }
                }
                vetoresProprios.setColumn(indice,vetorProprio);
                indice++;
            }
        }
        long tempoFinal = System.currentTimeMillis();
        long duracao = tempoFinal - tempoInicio;
        // reutilizamos o metodo de apresentaçao da funcionalidade 9
        apresentarResultadosEspectro(linhas, colunas, valoresProprios, vetoresProprios, duracao, "FÓRMULA FECHADA");
    }

}
