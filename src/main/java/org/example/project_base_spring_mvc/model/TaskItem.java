package org.example.project_base_spring_mvc.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TaskItem {
    private String id;
    @NotNull

    private String tittle;
    @NotNull
    @Size(min = 5, max = 100)

    private String deadline;
    @NotBlank(message = "Bat buoc nhap va phai la mot ngay trong tuong lai")



    private String priority;

    public TaskItem() {
    }
    public TaskItem(String id, String tittle, String deadline, String priority) {
        this.id = id;
        this.tittle = tittle;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
//TạolớpTaskItemchứathôngtincôngviệc,baogồmcácthuộctínhvàquytắcxácthực(Validation)bắtbuộcsau:1.id(String):Mãcôngviệc.2.title(String):Têncôngviệc.Ràngbuộc:Khôngđượcđểtrống,độdàitốithiểu5kýtự.3.deadline(LocalDate):Hạnhoànthành.Ràngbuộc:Bắtbuộcnhập,vàphảilàmộtngàyởtươnglaisovớithờiđiểmhiệntại.4.priority(String):Mứcđộưutiên.Ràngbuộc:Chỉđượcphépnhậnmộttrongbagiátrị"HIGH","MEDIUM",hoặc"LOW