package frc.robot;

import com.stzteam.features.marsprocessor.CreateCommand;
import com.stzteam.features.marsprocessor.RequestFactory;
import com.stzteam.mars.diagnostics.ActionStatus;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.requests.Request;

import edu.wpi.first.wpilibj.util.Color;
import frc.robot.Interfaces.ConveyorIO;
import frc.robot.Interfaces.ConveyorIO.ConveyorInputs;

@RequestFactory
public interface ConveyorRequest extends Request<ConveyorInputs, ConveyorIO> {

    public static final ModuleColorCode IDLE = ModuleColorCode.solid("IDLE", Severity.OK, Color.kBlue, "Conveyor en reposo");
    public static final ModuleColorCode FEEDING = ModuleColorCode.solid("FEEDING", Severity.OK, Color.kGreen, "Conveyor avanzando");
    public static final ModuleColorCode REJECTING = ModuleColorCode.solid("REJECTING", Severity.OK, Color.kOrange, "Conveyor en reversa");

    //---
    @CreateCommand(name = "stop")
    public static class Idle implements ConveyorRequest {

        @Override
        public ActionStatus apply(ConveyorInputs data, ConveyorIO actor){
            actor.stop();
            return ActionStatus.of(IDLE, "Idle");
        }
    }

    //solo un comando para feed y reversa
    @CreateCommand(name = "feedingCommand")
    public static class Feed implements ConveyorRequest {

        private final boolean reverse;

        public Feed(boolean reverse) {
            this.reverse = reverse;
        }

        @Override
        public ActionStatus apply(ConveyorInputs data, ConveyorIO actor){

            if (reverse == true){

                actor.setSpeed(-0.8);
                return ActionStatus.of(REJECTING, "Reverse");
            } else {
                actor.setSpeed(0.8); //cambiar velcoidad
                return ActionStatus.of(FEEDING, "Feeding");
            }

        }
    }

    
} 
    

