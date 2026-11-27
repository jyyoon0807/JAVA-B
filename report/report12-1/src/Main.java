import java.util.Scanner;

public class Main {
    static final int CLASS_COUNT = 2;
    static final int MAX_STUDENTS = 10;
    static final int SUBJECT_COUNT = 3; // 0: 국어, 1: 영어, 2: 수학

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 반별 실제 입력 인원수 저장
        int[] studentCounts = new int[CLASS_COUNT];

        // grade[반][학생][0: 학번, 1: 이름]
        String[][][] grade = new String[CLASS_COUNT][MAX_STUDENTS][2];
        // score[반][학생][과목]
        int[][][] score = new int[CLASS_COUNT][MAX_STUDENTS][SUBJECT_COUNT];
        // result[반][학생][0: 총점, 1: 반석차, 2: 학년석차]
        int[][][] result = new int[CLASS_COUNT][MAX_STUDENTS][3];
        // avg[반][학생]
        float[][] avg = new float[CLASS_COUNT][MAX_STUDENTS];

        String[] subjects = {"국어", "영어", "수학"};

        // 1. 데이터 입력 및 총점/평균 계산
        for (int c = 0; c < CLASS_COUNT; c++) {
            int count;
            while (true) {
                System.out.print((c + 1) + "반 학생 수 입력 (1~" + MAX_STUDENTS + "): ");
                count = sc.nextInt();
                if (count >= 1 && count <= MAX_STUDENTS) {
                    break;
                }
                System.out.println("인원수는 1명 이상 " + MAX_STUDENTS + "명 이하로 입력하세요.");
            }
            studentCounts[c] = count;

            for (int i = 0; i < count; i++) {
                System.out.print("[" + (c + 1) + "반] " + (i + 1) + "번째 학생 학번: ");
                grade[c][i][0] = sc.next();

                System.out.print("[" + (c + 1) + "반] " + (i + 1) + "번째 학생 이름: ");
                grade[c][i][1] = sc.next();

                int sum = 0;
                for (int s = 0; s < SUBJECT_COUNT; s++) {
                    System.out.print("[" + (c + 1) + "반] " + grade[c][i][1] + " 학생의 " + subjects[s] + " 성적 : ");
                    score[c][i][s] = sc.nextInt();
                    sum += score[c][i][s];
                }

                result[c][i][0] = sum;
                avg[c][i] = sum / (float) SUBJECT_COUNT;
            }
        }

        // 2. 반석차 계산
        for (int c = 0; c < CLASS_COUNT; c++) {
            int n = studentCounts[c];
            for (int i = 0; i < n; i++) {
                int rank = 1;
                for (int j = 0; j < n; j++) {
                    if (result[c][j][0] > result[c][i][0]) {
                        rank++;
                    }
                }
                result[c][i][1] = rank;
            }
        }

        // 3. 학년석차 계산 (전체 반 대상)
        for (int c1 = 0; c1 < CLASS_COUNT; c1++) {
            for (int i = 0; i < studentCounts[c1]; i++) {
                int gRank = 1;
                for (int c2 = 0; c2 < CLASS_COUNT; c2++) {
                    for (int j = 0; j < studentCounts[c2]; j++) {
                        if (result[c2][j][0] > result[c1][i][0]) {
                            gRank++;
                        }
                    }
                }
                result[c1][i][2] = gRank;
            }
        }

        // 4. 반별 석차 오름차순 정렬 및 출력
        System.out.println("\nReport");
        for (int c = 0; c < CLASS_COUNT; c++) {
            int n = studentCounts[c];

            // 총점 기준 내림차순 정렬 (연관된 모든 배열의 인덱스 함께 교환)
            for (int i = 0; i < n - 1; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (result[c][j][0] > result[c][i][0]) {
                        // 학번, 이름 교환
                        String[] tempInfo = grade[c][i];
                        grade[c][i] = grade[c][j];
                        grade[c][j] = tempInfo;

                        // 과목 점수 교환
                        int[] tempScore = score[c][i];
                        score[c][i] = score[c][j];
                        score[c][j] = tempScore;

                        // 총점, 반석차, 학년석차 교환
                        int[] tempResult = result[c][i];
                        result[c][i] = result[c][j];
                        result[c][j] = tempResult;

                        // 평균 교환
                        float tempAvg = avg[c][i];
                        avg[c][i] = avg[c][j];
                        avg[c][j] = tempAvg;
                    }
                }
            }

            System.out.println((c + 1) + "반");
            System.out.println("학번\t이름\t국어\t영어\t수학\t총점\t평균\t반석차\t학년석차");

            float classAvgSum = 0f;
            for (int i = 0; i < n; i++) {
                System.out.printf("%s\t%s\t%d\t%d\t%d\t%d\t%.2f\t%d\t%d%n",
                        grade[c][i][0],
                        grade[c][i][1],
                        score[c][i][0],
                        score[c][i][1],
                        score[c][i][2],
                        result[c][i][0],
                        avg[c][i],
                        result[c][i][1],
                        result[c][i][2]);
                classAvgSum += avg[c][i];
            }

            float classAvg = classAvgSum / n;
            System.out.println("학급 평균 : " + classAvg);
            System.out.println();
        }

        sc.close();
    }
}