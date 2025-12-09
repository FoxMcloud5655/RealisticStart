package net.foxmcloud.realisticstart;

import net.minecraftforge.common.ForgeConfigSpec;

public class RealisticStartConfig {

	private ForgeConfigSpec spec;
	//private IntValue method;

	public RealisticStartConfig() {
		final ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
		builder.comment();
		//builder.comment("Currently, there's nothing to configure.  This will change soon.");
		//this.method = builder.defineInRange("method", 3, 2, 3);
		this.spec = builder.build();
	}

	public ForgeConfigSpec getSpec() {
		return this.spec;
	}

	//public int getSimulationMethod() {
	//	return this.method.get();
	//}
}