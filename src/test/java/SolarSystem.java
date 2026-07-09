public class SolarSystem {
    static void main() {
        BasicStructure bb= new BasicStructure();
        bb.moon="2";
        bb.planet="3";
        bb.stars="10";
        System.out.println("Solar System is ready");

        SunFeature sf=new SunFeature();
        sf.color="yellow";
        sf.temp="1234k";
        
        MoonFeature mf=new MoonFeature();
        mf.color="white";
        mf.shape="round";

        StarFeature starf=new StarFeature();
        starf.name="Chandran";
        starf.color="mikly white";
    }

}
