/*
 * Aluno: Jonathan Rodrigues Feitosa
 * Prontuário: CB3030822
 * Matéria: CBTSWE1 – ADS 571
 */
public class Customer {
    private int customerId;
    private String custName;
    private String city;
    private int grade;
    private int salesmanId;

    public Customer() {}

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getCustName() { return custName; }
    public void setCustName(String custName) { this.custName = custName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getGrade() { return grade; }
    public void setGrade(int grade) { this.grade = grade; }

    public int getSalesmanId() { return salesmanId; }
    public void setSalesmanId(int salesmanId) { this.salesmanId = salesmanId; }
}