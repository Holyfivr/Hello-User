package se.holyfivr.reg.registry;

// Modellklass för medlem

public class Member {

    private String name;
    private String heroClass;
    private String experience;
    private String id;
    

    public Member(String name, String heroClass, String experience, String id) {
        this.name = name;
        this.heroClass = heroClass;
        this.experience = experience;
        this.id = id;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHeroClass() {
        return heroClass;
    }

    public void setHeroClass(String heroClass) {
        this.heroClass = heroClass;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


}
