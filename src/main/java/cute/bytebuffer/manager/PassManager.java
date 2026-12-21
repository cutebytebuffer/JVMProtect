package cute.bytebuffer.manager;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.passes.Pass;
import java.util.ArrayList;

public class PassManager {

    private ArrayList<Pass> passes = new ArrayList<>();

    public ArrayList getPasses() {
        return passes;
    }

    public void addPass(Pass pass) {
        passes.add(pass);
    }

    public void applyPasses(ClassPool classPool) {
        for (Pass pass : passes) {
            pass.apply(classPool);
            System.out.println("Applied " + pass.getName() + "to classpool.");
        }
    }


}
