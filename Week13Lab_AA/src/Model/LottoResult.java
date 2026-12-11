package Model;

public class LottoResult {

    private int id;
    private String generatedNumbers;

    public LottoResult(int id, String generatedNumbers) {
        this.id = id;
        this.generatedNumbers = generatedNumbers;
    }

    public int getId() {
        return id;
    }

    public String getGeneratedNumbers() {
        return generatedNumbers;
    }
}