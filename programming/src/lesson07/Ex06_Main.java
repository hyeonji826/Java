package lesson07;

import java.time.LocalDate;
import java.util.*;

// 영어사전
class WordDTO{
    private String word;
    private String meaning;
    private String level;
    private LocalDate regDate;

    public WordDTO(String word, String meaning, String level) {
        this.word = word;
        this.meaning = meaning;
        this.level = level;
        // 날짜는 직접 넣도록 수정
        this.regDate = LocalDate.now();
    }


    // getter & setter 생성
    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public LocalDate getRegDate() {
        return regDate;
    }

    public void setRegDate(LocalDate regDate) {
        this.regDate = regDate;
    }

    @Override
    public String toString() {
        return "[단어] "+word+"| 뜻:"+meaning+"| 레벨: "+level+"| 등록일: "+regDate;
    }
}

// controller 생성
class WordController{
    private final WordService service = new WordService();

    public void register(String word, String meaning, int levelNum) {
        String level =convertLevel((levelNum)) ;
        if(level==null){
            System.out.println("잘못된 레벨입니다.(1:초급, 2:중급, 3:고급");
            return;
        }try{
            WordDTO dto = new WordDTO (word,meaning,level);
            service.register(dto);
        }catch(IllegalArgumentException e){
            System.out.println("등록실패: "+e.getMessage());
        }
    }
    private String convertLevel(int levelNum) {
        return switch (levelNum){
            case 1 -> "초급";
            case 2 -> "중급";
            case 3 -> "고급";
            default -> null;
        };
    }
    // 내가 한 코드
//    public void list(){
//        service.list();
//    }
    // 강사님 코드
    public void printAllWords() {
        List<WordDTO> list = service.getAllWords();
        if(list.isEmpty()){
            System.out.println("등록된 단어가 없습니다.");
        }else{
            System.out.println("등록된 단어 목록");
            for(WordDTO dto : list){
                System.out.println("-"+dto);
            }
        }
    }
 public void query (String word) {
        WordDTO dto = service.findWord(word);
        if(dto==null){
            System.out.println(word+"단어는 등록되어 있지 않습니다.");
        }else{
            System.out.println("조회 결과: "+dto);
        }
 }
}

// Service 클래스 생성
class WordService{
    private final WordRepository repository = new WordRepository();
    public void register(WordDTO dto) {
        if(dto.getWord().isBlank() || dto.getMeaning().isBlank()){
            throw new IllegalArgumentException("단어와 뜻은 반드시 입력해야 합니다.");
        }
        repository.save(dto);
    }
    // 내가 한 코드
//    public void list(){
//        repository.list();
//    }
    // 강사님 코드
    public List<WordDTO> getAllWords() {
        return repository.findAll();
    }
    public WordDTO findWord(String word) {
        return repository.findByWord(word);
    }
}

// Repository 클래스 생성
class WordRepository{
     private final Map<String,WordDTO> wordMap = new HashMap<>();
    // Map 으로 쓴 이유, interface에 등록된 이름으로 써도 무방하기 때문에 (다형성)
    public void save(WordDTO dto) {
        wordMap.put(dto.getWord(),dto);
        System.out.println("저장 완료: "+dto.getWord());
    }
    // 내가 한 코드
//    public void list() {
//        for(Map.Entry<String,WordDTO> entry : wordMap.entrySet()){
//            System.out.println(entry.getKey()+": "+entry.getValue());
//        }
//    }
    // 강사님 코드
    public List<WordDTO> findAll() {
        return new ArrayList<>(wordMap.values());
    }
    public WordDTO findByWord(String word) {
        return wordMap.get(word);
    }
}


public class Ex06_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WordController controller = new WordController();

        // 무한루프
        while(true){
            System.out.println("영어 단어 사전");
            System.out.println("1. 단어 등록");
            System.out.println("2. 전체 단어 목록 보기");
            System.out.println("3. 단어 상세 조회");
            System.out.println("0. 종료");
            System.out.print("선택: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch(choice) {
                case 0 -> {
                    System.out.println("프로그램을 종료합니다.");
                    sc.close();
                    return;
                }
                case 1 -> {
                    System.out.print("영단어 입력: ");
                    String word = sc.nextLine();
                    System.out.print("뜻 입력: ");
                    String meaning = sc.nextLine();
                    System.out.print("레벨 선택(1:초급, 2:중급, 3:고급): ");
                    int level = Integer.parseInt(sc.nextLine());


                    // 단어 등록
                    controller.register(word,meaning,level);
                }
                // 내가 한 코드
//                case 2 -> {
//                    System.out.println("등록한 목록 보기");
//                    controller.list();
//                }
                // 강사님 코드
                case 2 -> controller.printAllWords();
                case 3 -> {
                    System.out.print("조회할 영단어 입력: ");
                    String word = sc.nextLine();
                    controller.query(word);
                }
                default -> System.out.println("잘못된 메뉴입니다.");
            }
        }
    }
}














