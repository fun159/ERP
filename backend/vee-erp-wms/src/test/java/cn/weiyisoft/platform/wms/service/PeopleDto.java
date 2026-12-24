package cn.weiyisoft.platform.wms.service;

public class PeopleDto {

    // id
    private Long id;

    // 姓名
    private String name;

    // 性别(0:女，1：男)
    private Integer gender;

    // 性别 label
    private String genderLabel;

    public PeopleDto() {
    }

    public PeopleDto(Long id, String name, Integer gender, String genderLabel) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.genderLabel = genderLabel;
    }


    @Override
    public String toString() {
        return "PeopleDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                ", genderLabel='" + genderLabel + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getGender() {
        return gender;
    }

    public void setGender(Integer gender) {
        this.gender = gender;
    }

    public String getGenderLabel() {
        return genderLabel;
    }

    public void setGenderLabel(String genderLabel) {
        this.genderLabel = genderLabel;
    }
}
