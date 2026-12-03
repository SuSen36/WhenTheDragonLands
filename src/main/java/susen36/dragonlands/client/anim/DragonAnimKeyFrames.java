package susen36.dragonlands.client.anim;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class DragonAnimKeyFrames {
	public static final AnimationDefinition attack1 = AnimationDefinition.Builder.withLength(2.0F)
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-115.3532F, 3.2653F, 11.1913F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-95.1338F, 1.7295F, 3.5771F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.665F, KeyframeAnimations.degreeVec(-100.4224F, 1.4575F, -1.1966F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.165F, KeyframeAnimations.degreeVec(-75.8301F, -5.689F, -16.5426F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-84.9547F, 9.0053F, -12.3242F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.705F, KeyframeAnimations.degreeVec(-76.8402F, -3.1146F, -15.4428F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.135F, KeyframeAnimations.posVec(-1.1923F, 5.8666F, 2.4884F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(6.1296F, 2.1534F, -3.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.705F, KeyframeAnimations.posVec(0.7506F, 0.8405F, -0.9097F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.74F, KeyframeAnimations.posVec(0.6749F, 1.1374F, -2.2536F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.94F, KeyframeAnimations.posVec(0.2347F, 3.5155F, 1.0978F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(65.9862F, 15.3449F, -3.5234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(45.0681F, 6.8014F, -2.947F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-117.4732F, 16.8722F, 4.2915F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.185F, KeyframeAnimations.posVec(-1.8378F, -1.1571F, 2.1181F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(6.4057F, 0.4075F, 0.5015F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.625F, KeyframeAnimations.posVec(1.9937F, -1.8115F, 1.3628F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.91F, KeyframeAnimations.posVec(0.422F, 2.6643F, -2.5154F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.51F, KeyframeAnimations.degreeVec(86.4591F, 6.4268F, 2.4697F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(72.5165F, 4.9753F, 1.6655F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.585F, KeyframeAnimations.degreeVec(70.8591F, 1.3863F, 0.3781F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(3.0F, -12.87F, -3.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.51F, KeyframeAnimations.posVec(-2.3F, -4.4F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.11F, KeyframeAnimations.degreeVec(37.1894F, 1.6499F, -20.5739F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.47F, KeyframeAnimations.degreeVec(47.9852F, 4.6526F, -11.7493F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61F, KeyframeAnimations.degreeVec(37.3889F, 1.7533F, -21.5538F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.09F, KeyframeAnimations.degreeVec(-56.0482F, -14.9432F, -3.0454F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4F, KeyframeAnimations.degreeVec(-47.7371F, -20.633F, -6.8832F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-64.2194F, -1.7274F, 0.8383F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.64F, KeyframeAnimations.degreeVec(-55.9155F, -14.4851F, -2.8037F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.915F, KeyframeAnimations.degreeVec(-57.0364F, -14.4721F, -2.7694F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.025F, KeyframeAnimations.posVec(0.2739F, 3.4057F, 0.902F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.07F, KeyframeAnimations.posVec(0.466F, 2.4692F, -0.188F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4F, KeyframeAnimations.posVec(0.3808F, 0.9871F, 0.8599F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.645F, KeyframeAnimations.posVec(2.2899F, 3.6053F, -0.4496F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.7F, KeyframeAnimations.posVec(-0.4964F, 0.8383F, 0.0947F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.94F, KeyframeAnimations.posVec(-0.1061F, 3.9189F, -0.082F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1F, KeyframeAnimations.degreeVec(-50.5526F, -0.2866F, 7.0956F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.435F, KeyframeAnimations.degreeVec(-66.6234F, -8.289F, 5.895F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-49.2988F, 6.2363F, 8.4516F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.63F, KeyframeAnimations.degreeVec(-51.1475F, 0.4873F, 7.2772F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.92F, KeyframeAnimations.degreeVec(-47.8848F, 0.1018F, 7.1955F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.135F, KeyframeAnimations.degreeVec(2.9673F, -0.2577F, -5.8092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.405F, KeyframeAnimations.degreeVec(42.1651F, 17.3889F, -83.8349F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.55F, KeyframeAnimations.degreeVec(66.6782F, 24.0069F, -62.3468F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.605F, KeyframeAnimations.degreeVec(69.0411F, -6.7187F, 2.3115F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(4.4545F, -5.4835F, 41.8733F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(20.9218F, -10.5543F, 45.3347F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.46F, KeyframeAnimations.degreeVec(11.4094F, 1.4895F, -13.6215F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.595F, KeyframeAnimations.degreeVec(1.0592F, -0.7457F, 0.9944F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.255F, KeyframeAnimations.degreeVec(-30.7939F, 5.7084F, -14.1055F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.56F, KeyframeAnimations.degreeVec(-52.1365F, -3.1775F, 15.0103F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-111.2823F, 10.8584F, -47.9597F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.67F, KeyframeAnimations.degreeVec(-114.857F, 14.9069F, -56.0061F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.34F, KeyframeAnimations.degreeVec(-36.2449F, 7.9922F, 1.7255F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.83F, KeyframeAnimations.degreeVec(-40.7551F, 3.5283F, 0.296F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.825F, KeyframeAnimations.posVec(3.7196F, 0.4456F, -3.2318F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.135F, KeyframeAnimations.degreeVec(-54.6086F, 4.7237F, 1.1529F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-85.4618F, 61.708F, 5.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.555F, KeyframeAnimations.degreeVec(-103.2797F, 51.4787F, -25.0395F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.615F, KeyframeAnimations.degreeVec(-58.5657F, -22.0417F, 7.2613F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(8.5727F, -38.6997F, -3.0646F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.665F, KeyframeAnimations.degreeVec(15.7852F, -41.3379F, -0.3514F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.82F, KeyframeAnimations.degreeVec(-1.2404F, -46.6646F, -11.3053F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-49.9807F, -41.7748F, -0.3415F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.395F, KeyframeAnimations.degreeVec(-66.6526F, 5.3819F, 2.0869F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.595F, KeyframeAnimations.degreeVec(-45.1612F, 0.0F, 0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.82F, KeyframeAnimations.degreeVec(-43.3308F, -0.0036F, -0.1124F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.275F, KeyframeAnimations.degreeVec(46.4341F, -24.1157F, 5.0485F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.555F, KeyframeAnimations.degreeVec(59.79F, -14.828F, 2.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(42.5F, 40.5F, 2.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(34.0636F, -48.9226F, 14.083F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.275F, KeyframeAnimations.degreeVec(-1.9039F, 3.824F, 0.0023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.555F, KeyframeAnimations.degreeVec(0.156F, 0.2575F, -0.2106F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(13.0F, -50.4715F, -17.55F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.71F, KeyframeAnimations.degreeVec(13.9741F, -49.9305F, -19.5845F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.075F, KeyframeAnimations.degreeVec(17.7728F, -47.6716F, -27.6675F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.735F, KeyframeAnimations.degreeVec(-23.1303F, -5.7755F, -3.3141F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.56F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0954F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(0.0F, 0.0F, 8.6697F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.29F, KeyframeAnimations.degreeVec(-9.5304F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-10.0F, 10.0F, -1.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.7F, KeyframeAnimations.degreeVec(4.4878F, 1.3626F, -0.1334F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-18.4278F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-16.0F, 15.0F, -2.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.81F, KeyframeAnimations.degreeVec(8.9416F, 0.3149F, -0.0372F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-18.429F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-15.5F, 14.0F, -2.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.81F, KeyframeAnimations.degreeVec(8.3261F, 0.2879F, -0.0429F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-11.1489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-9.5F, 8.5F, -0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.705F, KeyframeAnimations.degreeVec(3.3359F, 1.1047F, -0.0662F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.31F, KeyframeAnimations.degreeVec(32.0391F, 49.4703F, -12.7311F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.55F, KeyframeAnimations.degreeVec(31.3861F, 46.313F, -13.0141F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.64F, KeyframeAnimations.degreeVec(32.1335F, 31.5334F, -5.875F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.76F, KeyframeAnimations.degreeVec(-2.1913F, 22.5091F, 2.644F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition attack2 = AnimationDefinition.Builder.withLength(2.0F)
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-107.3426F, 1.4693F, 1.1134F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.525F, KeyframeAnimations.degreeVec(-101.1174F, 1.4056F, -1.571F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.315F, KeyframeAnimations.degreeVec(-82.7232F, 5.9559F, -11.1879F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-74.8533F, -16.3205F, -18.5904F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.56F, KeyframeAnimations.degreeVec(-77.3246F, -3.5822F, -15.4065F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.055F, KeyframeAnimations.posVec(-0.1778F, 3.7002F, -2.1505F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.23F, KeyframeAnimations.posVec(1.476F, 3.9137F, 1.3096F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(-6.7562F, 2.8562F, 1.6839F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.56F, KeyframeAnimations.posVec(0.3137F, -0.01F, -0.2624F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.645F, KeyframeAnimations.posVec(0.3863F, 0.212F, -2.0633F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.915F, KeyframeAnimations.posVec(0.3054F, 3.4937F, 2.1145F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.51F, KeyframeAnimations.degreeVec(65.889F, 0.3904F, -0.0141F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(51.4605F, -1.5753F, 0.5303F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-54.5925F, 0.1734F, -2.9647F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-120.333F, 13.1933F, 6.4739F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-123.0431F, 7.1963F, 6.9343F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-120.0502F, -8.2673F, -0.0775F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.085F, KeyframeAnimations.posVec(0.1821F, 2.5433F, 1.5191F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(-6.3284F, 1.0814F, -3.0087F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.625F, KeyframeAnimations.posVec(1.3692F, -1.6723F, 1.2936F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.91F, KeyframeAnimations.posVec(0.3822F, 2.6471F, -2.5859F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.495F, KeyframeAnimations.degreeVec(90.6983F, -4.7678F, -2.2964F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(67.0488F, -2.5164F, -0.753F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.57F, KeyframeAnimations.degreeVec(70.8258F, 1.1714F, 0.3061F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(3.0F, 12.87F, 3.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.51F, KeyframeAnimations.posVec(2.3F, -4.4F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.13F, KeyframeAnimations.degreeVec(23.1584F, 0.4529F, -5.2941F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.405F, KeyframeAnimations.degreeVec(42.4299F, -17.4799F, 83.7114F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.45F, KeyframeAnimations.degreeVec(51.0496F, -22.292F, 70.1281F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.55F, KeyframeAnimations.degreeVec(66.8895F, -23.9946F, 62.3392F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.605F, KeyframeAnimations.degreeVec(68.7604F, 7.408F, -2.0003F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(4.4573F, 5.4845F, -41.8722F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(20.9431F, 10.4103F, -46.0063F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.46F, KeyframeAnimations.degreeVec(12.5901F, -1.3861F, 13.5306F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.635F, KeyframeAnimations.degreeVec(1.5098F, 0.7464F, -1.1963F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.255F, KeyframeAnimations.degreeVec(-32.5174F, -5.7782F, 13.8533F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.56F, KeyframeAnimations.degreeVec(-52.3858F, 2.8871F, -15.1296F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-111.2809F, -10.859F, 47.9575F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.67F, KeyframeAnimations.degreeVec(-110.6902F, -19.0983F, 52.7927F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.34F, KeyframeAnimations.degreeVec(-37.9176F, -6.0713F, -0.1984F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.65F, KeyframeAnimations.degreeVec(-44.8979F, -3.9748F, 0.9728F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.895F, KeyframeAnimations.degreeVec(-48.8325F, -14.327F, -2.2482F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.835F, KeyframeAnimations.posVec(-4.0893F, 1.0893F, -4.0278F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.145F, KeyframeAnimations.degreeVec(-49.1699F, -6.9669F, 1.2915F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-85.693F, -61.5427F, -4.8499F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.555F, KeyframeAnimations.degreeVec(-103.1207F, -51.1434F, 25.0233F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.63F, KeyframeAnimations.degreeVec(-33.7683F, 37.7733F, -8.4236F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(8.568F, 38.7F, 3.0646F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.82F, KeyframeAnimations.degreeVec(-1.9871F, 48.5029F, 12.6642F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.92F, KeyframeAnimations.degreeVec(-21.8407F, 46.0903F, 7.4309F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-49.6215F, 42.4174F, -0.1072F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(-70.7037F, 8.5001F, 1.4077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.575F, KeyframeAnimations.degreeVec(-47.3752F, -1.1684F, -0.7209F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.63F, KeyframeAnimations.degreeVec(-45.2506F, 0.0004F, -0.4327F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.89F, KeyframeAnimations.degreeVec(-54.2625F, 0.0415F, 6.5823F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(3.6286F, 0.3162F, -9.5801F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(1.5932F, -0.6435F, 4.5117F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.15F, KeyframeAnimations.degreeVec(-28.2831F, 5.3572F, 2.0063F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-33.6386F, -9.9247F, -1.2108F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.58F, KeyframeAnimations.degreeVec(-30.7816F, 2.9109F, 1.1929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.9F, KeyframeAnimations.degreeVec(-32.0377F, 3.1369F, 1.1878F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.03F, KeyframeAnimations.posVec(-0.0964F, 1.9683F, -0.7907F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.125F, KeyframeAnimations.posVec(-0.534F, 1.5703F, 1.287F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(-0.8482F, 3.0104F, -1.92F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.575F, KeyframeAnimations.posVec(0.3843F, 1.8097F, -0.1382F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.675F, KeyframeAnimations.posVec(0.2597F, 0.2349F, 1.2083F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.915F, KeyframeAnimations.posVec(-0.1437F, 5.1153F, -3.1437F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.15F, KeyframeAnimations.degreeVec(-53.0636F, 1.6727F, -0.2186F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-54.4404F, -4.0376F, -1.49F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.575F, KeyframeAnimations.degreeVec(-50.1562F, -0.1456F, -0.6666F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.275F, KeyframeAnimations.degreeVec(42.1394F, 8.3015F, -8.3184F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.555F, KeyframeAnimations.degreeVec(48.284F, 1.786F, 0.102F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(30.5F, -57.0F, 8.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(36.9277F, -48.1992F, 10.75F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.55F, KeyframeAnimations.degreeVec(36.3938F, -45.5674F, 10.7817F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.635F, KeyframeAnimations.degreeVec(34.038F, -32.1696F, 4.7396F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.275F, KeyframeAnimations.degreeVec(2.9336F, -4.0689F, 0.0023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.555F, KeyframeAnimations.degreeVec(0.21F, 0.8392F, 0.1872F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(17.5F, 45.5598F, 15.6F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.73F, KeyframeAnimations.degreeVec(-23.8788F, 4.9451F, 2.0213F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.56F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.1489F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(0.0F, 0.0F, 8.2987F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.39F, KeyframeAnimations.degreeVec(-11.2433F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.665F, KeyframeAnimations.degreeVec(4.2513F, -0.001F, 0.0012F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.31F, KeyframeAnimations.degreeVec(-22.4684F, -0.0632F, -0.4842F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-18.5F, -8.0F, 1.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.81F, KeyframeAnimations.degreeVec(8.8875F, -0.183F, 0.0386F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-14.5983F, 0.0F, 0.4868F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-19.5F, -8.5F, 1.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.815F, KeyframeAnimations.degreeVec(8.3177F, -0.1608F, 0.026F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.305F, KeyframeAnimations.degreeVec(-8.7714F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-12.1343F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.715F, KeyframeAnimations.degreeVec(3.0681F, -0.0093F, -0.0009F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(30.042F, 52.0626F, -16.1454F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.695F, KeyframeAnimations.degreeVec(33.6622F, 36.4515F, -3.286F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.76F, KeyframeAnimations.degreeVec(-1.389F, -9.7986F, -1.9929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition fireball = AnimationDefinition.Builder.withLength(1.333F)
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2833F, KeyframeAnimations.degreeVec(-84.6241F, 5.9575F, 7.8633F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.133F, KeyframeAnimations.degreeVec(-84.7913F, 5.8477F, 7.6289F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.22F, KeyframeAnimations.degreeVec(-89.7986F, -0.4025F, -10.3452F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.133F, KeyframeAnimations.degreeVec(-93.6508F, -1.2087F, -10.4097F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.posVec(-0.0489F, 2.5785F, -4.5198F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.9964F, KeyframeAnimations.posVec(-0.0489F, 0.0873F, 0.6846F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2833F, KeyframeAnimations.degreeVec(49.316F, -0.5F, 0.25F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1364F, KeyframeAnimations.degreeVec(48.9812F, -0.4861F, 0.2422F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2833F, KeyframeAnimations.degreeVec(-84.6241F, -5.9575F, -7.8633F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1297F, KeyframeAnimations.degreeVec(-84.2764F, -5.8619F, -7.73F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2799F, KeyframeAnimations.degreeVec(-88.5621F, 0.1257F, 10.3516F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(-87.4573F, -0.0597F, 10.3586F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1297F, KeyframeAnimations.degreeVec(-94.5548F, 1.2143F, 10.1698F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.posVec(-0.0489F, 1.4997F, -4.5135F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0131F, KeyframeAnimations.posVec(-0.0489F, -0.9689F, 0.4953F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1999F, KeyframeAnimations.degreeVec(50.0062F, 0.5169F, -0.239F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0897F, KeyframeAnimations.degreeVec(49.316F, 0.5F, -0.25F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1966F, KeyframeAnimations.degreeVec(1.985F, 0.74F, -0.7601F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.05F, KeyframeAnimations.degreeVec(1.0592F, 0.7457F, -0.1924F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0897F, KeyframeAnimations.degreeVec(1.0592F, 0.7457F, -0.1924F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2666F, KeyframeAnimations.degreeVec(-40.6082F, -3.6744F, 0.8291F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3199F, KeyframeAnimations.degreeVec(-39.4804F, -3.6756F, 0.7578F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0931F, KeyframeAnimations.degreeVec(-46.1717F, -3.5573F, 1.1798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.07F, KeyframeAnimations.posVec(0.4711F, 3.7029F, 2.0798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.667F, KeyframeAnimations.posVec(6.0F, 3.3547F, 2.3964F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2499F, KeyframeAnimations.degreeVec(-45.1612F, 0.0F, -0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.05F, KeyframeAnimations.degreeVec(-45.1612F, 0.0F, -0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2397F, KeyframeAnimations.degreeVec(-51.5044F, 0.0297F, 4.8189F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2833F, KeyframeAnimations.degreeVec(1.0592F, -0.7457F, 0.1924F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2299F, KeyframeAnimations.degreeVec(-41.3825F, 3.6113F, -0.8793F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0164F, KeyframeAnimations.degreeVec(-46.6213F, 3.5478F, -1.2076F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.667F, KeyframeAnimations.posVec(6.0F, 3.3547F, 2.3964F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2833F, KeyframeAnimations.degreeVec(-45.1612F, 0.0F, 0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0831F, KeyframeAnimations.degreeVec(-45.1612F, 0.0F, 0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1066F, KeyframeAnimations.degreeVec(13.2267F, -0.0552F, 0.0153F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2733F, KeyframeAnimations.degreeVec(89.3172F, 0.1118F, 0.029F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(97.5149F, 0.0028F, 0.1192F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(17.7978F, 0.0505F, -0.1239F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(12.509F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.102F, 0.0057F, -0.0434F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(60.1796F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.667F, KeyframeAnimations.degreeVec(67.3132F, -0.0738F, -0.1424F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.05F, KeyframeAnimations.degreeVec(5.1032F, 0.191F, -0.2587F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.11F, KeyframeAnimations.degreeVec(31.4885F, -29.3617F, 2.1458F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(14.9625F, 4.5937F, 0.1414F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.667F, KeyframeAnimations.degreeVec(30.4082F, -25.0551F, 0.9075F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1164F, KeyframeAnimations.degreeVec(33.0048F, -29.7549F, 1.3236F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2033F, KeyframeAnimations.degreeVec(-1.9958F, 0.0359F, -0.0013F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.245F, KeyframeAnimations.degreeVec(5.273F, 0.0075F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(12.0244F, 0.0065F, -0.0272F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-9.4057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1364F, KeyframeAnimations.degreeVec(-30.6812F, -0.0302F, 0.0204F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2033F, KeyframeAnimations.degreeVec(-8.0904F, -0.0007F, 0.0165F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.245F, KeyframeAnimations.degreeVec(-12.9948F, -0.0119F, 0.0341F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(-16.5596F, -0.0415F, 0.0697F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-6.2239F, -0.0322F, 0.0057F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.133F, KeyframeAnimations.degreeVec(6.9248F, -0.0146F, -0.0513F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1733F, KeyframeAnimations.degreeVec(-9.5689F, -0.0051F, 0.0143F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2033F, KeyframeAnimations.degreeVec(-17.0538F, 0.0071F, 0.0045F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.245F, KeyframeAnimations.degreeVec(-25.036F, 0.0213F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(-31.4903F, 0.0129F, -0.0446F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.667F, KeyframeAnimations.degreeVec(3.382F, -0.0206F, -0.0034F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1764F, KeyframeAnimations.degreeVec(9.0133F, -0.0078F, 0.0015F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1733F, KeyframeAnimations.degreeVec(-11.2953F, 0.005F, 0.005F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2033F, KeyframeAnimations.degreeVec(-19.1686F, 0.0312F, -0.0076F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.245F, KeyframeAnimations.degreeVec(-27.6154F, 0.0687F, -0.0301F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(-34.7376F, -0.0085F, -0.0057F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.667F, KeyframeAnimations.degreeVec(3.5925F, 0.0523F, -0.0469F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.173F, KeyframeAnimations.degreeVec(8.5879F, 0.0052F, -0.0093F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0966F, KeyframeAnimations.degreeVec(1.1055F, 0.0014F, -0.0206F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(-20.0757F, -0.0018F, 0.0222F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-1.0617F, 0.1265F, -0.0761F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1597F, KeyframeAnimations.degreeVec(4.1222F, 0.0249F, -0.0195F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.11F, KeyframeAnimations.degreeVec(32.0961F, 30.3357F, -1.9092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(14.9525F, -3.7445F, -3.4691F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.667F, KeyframeAnimations.degreeVec(30.281F, 23.6162F, -0.9812F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1397F, KeyframeAnimations.degreeVec(33.1154F, 32.4483F, -1.2024F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.333F, KeyframeAnimations.degreeVec(-5.55F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.667F, KeyframeAnimations.degreeVec(3.9F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6998F, KeyframeAnimations.degreeVec(-0.8038F, -0.0519F, -0.0366F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.475F, KeyframeAnimations.degreeVec(-1.9951F, -0.0266F, -0.0518F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition fly_fireball = AnimationDefinition.Builder.withLength(1.167F)
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.318F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.8F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(0.3187F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 2.8F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.posVec(0.0F, 0.3008F, 0.0221F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.posVec(0.0F, -3.4879F, 0.0551F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.posVec(0.0F, 0.295F, 0.0221F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.posVec(0.0F, 2.8F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4806F, -14.3239F, 19.0361F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.4048F, -14.3239F, -45.3614F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(16.799F, -14.3239F, -30.5298F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(13.7922F, -14.3239F, 31.6553F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.4806F, -14.3239F, 19.0361F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.0277F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 25.6551F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -21.0504F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 13.4629F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.0277F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.4718F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.474F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(-1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(-1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.4603F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4626F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4806F, 14.3239F, -19.0361F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.4048F, 14.3239F, 45.3614F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(16.799F, 14.3239F, 30.5298F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(13.7922F, 14.3239F, -31.6553F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.4806F, 14.3239F, -19.0361F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -64.0277F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -25.6551F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 21.0504F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -13.4629F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -64.0277F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.4718F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.474F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(-1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(-1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.4603F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4626F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.2319F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(7.8179F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-10.2277F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-5.9727F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.2319F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.2998F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-0.6621F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-4.8031F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.544F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(1.2998F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.3989F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-1.2926F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-3.6045F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.5785F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.3989F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-1.1681F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-2.2347F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(1.8507F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.0182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-3.2357F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.0873F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-1.2662F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(0.7057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-3.2357F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.879F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(17.2177F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-9.1137F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-10.9562F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.879F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.2677F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(18.3671F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(63.6592F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(10.1129F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(5.2677F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.5479F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-2.477F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-1.55F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.3366F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(1.5479F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.3452F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-2.8564F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-0.3478F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.8249F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.3452F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.9262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-2.6672F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.9237F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.7508F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.9262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-1.9468F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.0113F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.129F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.0131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.6993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-0.8389F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.6984F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(1.0833F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.6993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.848F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.4361F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.8482F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-0.1781F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.848F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4296F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.6243F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.431F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-1.404F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.4296F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5275F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(2.489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(1.5297F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.3504F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-1.5275F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.3213F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(2.8582F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.3238F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.8288F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.3213F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.9489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(2.6583F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-0.9465F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.744F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.9489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail11", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0302F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.9291F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-2.0284F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.1129F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(2.0302F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail12", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.7072F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.8158F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-2.7064F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-1.061F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(2.7072F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition fly = AnimationDefinition.Builder.withLength(1.167F).looping()
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.318F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.8F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(0.3187F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 2.8F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.posVec(0.0F, 0.3008F, 0.0221F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.posVec(0.0F, -3.4879F, 0.0551F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.posVec(0.0F, 0.295F, 0.0221F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.posVec(0.0F, 2.8F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4806F, -14.3239F, 19.0361F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.4048F, -14.3239F, -45.3614F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(16.799F, -14.3239F, -30.5298F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(13.7922F, -14.3239F, 31.6553F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.4806F, -14.3239F, 19.0361F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.0277F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 25.6551F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -21.0504F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 13.4629F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.0277F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.4718F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.474F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(-1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(-1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.4603F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4626F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4806F, 14.3239F, -19.0361F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.4048F, 14.3239F, 45.3614F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(16.799F, 14.3239F, 30.5298F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(13.7922F, 14.3239F, -31.6553F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.4806F, 14.3239F, -19.0361F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -64.0277F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -25.6551F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 21.0504F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -13.4629F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -64.0277F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.4718F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.474F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(-1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(-1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.4603F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4626F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3833F, KeyframeAnimations.degreeVec(1.466F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7833F, KeyframeAnimations.degreeVec(1.4683F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.2319F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(4.3179F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-7.2277F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-4.9727F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(7.2319F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.2998F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-3.6621F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-1.3031F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(3.544F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(1.2998F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.3989F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-3.7926F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.3955F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(3.8285F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.3989F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-3.1681F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.0153F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(3.3507F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.0182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-3.2357F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-1.9127F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(3.2338F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.2057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-3.2357F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.879F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(8.2177F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.8863F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-7.9562F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.879F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.2677F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(21.3671F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(17.6592F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.1129F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(5.2677F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.5479F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-2.477F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-1.55F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.3366F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(1.5479F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.3452F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-2.8564F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-0.3478F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.8249F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.3452F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.9262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-2.6672F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.9237F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.7508F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.9262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-1.9468F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.0113F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.129F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.0131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.6993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-0.8389F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.6984F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(1.0833F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.6993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.848F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.4361F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.8482F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-0.1781F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.848F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4296F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.6243F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(2.431F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-1.404F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-2.4296F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5275F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(2.489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(1.5297F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.3504F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-1.5275F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.3213F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(2.8582F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.3238F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.8288F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(-0.3213F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.9489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(2.6583F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-0.9465F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.744F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(0.9489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail11", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0302F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.9291F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-2.0284F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.1129F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(2.0302F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail12", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.7072F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.8158F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-2.7064F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-1.061F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.167F, KeyframeAnimations.degreeVec(2.7072F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition fly_to_ground = AnimationDefinition.Builder.withLength(2.5F)
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-91.0992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-70.1978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(-0.0189F, 4.8215F, -0.2398F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.posVec(-0.2852F, 5.9876F, -0.9081F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.posVec(0.0327F, 3.7947F, -0.5753F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.99F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(32.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(-53.2981F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-50.8981F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-53.2981F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.99F, KeyframeAnimations.degreeVec(-53.2981F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(-108.1093F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-105.5093F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-108.1093F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.99F, KeyframeAnimations.degreeVec(-108.1093F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(0.1948F, 4.733F, -0.2443F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.posVec(0.4059F, 3.6103F, -0.509F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.posVec(0.4978F, 6.1892F, -0.3712F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.posVec(0.432F, 3.6103F, -0.468F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.99F, KeyframeAnimations.posVec(0.4059F, 3.6103F, -0.509F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(56.7361F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(51.7361F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(56.7361F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.99F, KeyframeAnimations.degreeVec(56.7361F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6F, KeyframeAnimations.degreeVec(-3.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 2.8F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.55F, KeyframeAnimations.posVec(0.0F, 15.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.posVec(0.0F, -1.2F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.18F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(37.0529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.18F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-54.8697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(-0.0047F, 5.4393F, 0.0075F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.18F, KeyframeAnimations.posVec(-0.0118F, 3.5105F, 0.0148F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.posVec(-0.0853F, 3.0017F, -0.5664F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.posVec(-0.1139F, 2.9986F, -0.0287F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.99F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.18F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-51.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.18F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-2.4754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.18F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-30.2962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.posVec(0.0196F, 5.3F, -0.0054F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.96F, KeyframeAnimations.posVec(0.0322F, 5.3447F, -0.0086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.18F, KeyframeAnimations.posVec(0.0397F, 3.2203F, -0.0105F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.posVec(0.0277F, 2.6001F, 0.0253F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.posVec(-0.0197F, 2.7083F, 0.023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.99F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.18F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3116F, KeyframeAnimations.degreeVec(-51.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.66F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.879F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.211F, KeyframeAnimations.degreeVec(-1.491F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.2677F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.211F, KeyframeAnimations.degreeVec(1.2643F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4806F, -14.3239F, 19.0361F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.38F, KeyframeAnimations.degreeVec(8.0F, -14.0F, -50.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.86F, KeyframeAnimations.degreeVec(10.0F, -20.0F, 9.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.13F, KeyframeAnimations.degreeVec(7.0F, -23.0F, 13.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6685F, KeyframeAnimations.degreeVec(21.0F, -31.0F, 5.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0048F, KeyframeAnimations.degreeVec(29.9564F, -34.7422F, -0.6459F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.0277F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.33F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.72F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -18.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.13F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 19.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6213F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 12.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.9646F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.2319F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.211F, KeyframeAnimations.degreeVec(-13.0195F, -0.5957F, 0.0777F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.2998F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.211F, KeyframeAnimations.degreeVec(3.4973F, -0.05F, 0.007F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.3989F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.211F, KeyframeAnimations.degreeVec(6.6557F, -0.0183F, 0.0003F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.211F, KeyframeAnimations.degreeVec(5.558F, -0.0091F, -0.0099F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-3.2357F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.211F, KeyframeAnimations.degreeVec(1.044F, -0.0174F, -0.0178F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4806F, 14.3239F, -19.0361F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.38F, KeyframeAnimations.degreeVec(8.0F, 14.0F, 50.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.86F, KeyframeAnimations.degreeVec(10.0F, 20.0F, -9.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.13F, KeyframeAnimations.degreeVec(7.0F, 23.0F, -13.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6685F, KeyframeAnimations.degreeVec(21.0F, 31.0F, -5.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0048F, KeyframeAnimations.degreeVec(30.6817F, 37.7552F, 0.5318F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -64.0277F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.33F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.72F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 18.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.13F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -19.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6213F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -12.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.9646F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.5479F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2303F, KeyframeAnimations.degreeVec(-5.5017F, 0.0099F, -0.1238F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.9489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail11", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0302F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail12", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.7072F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.3452F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2497F, KeyframeAnimations.degreeVec(-0.7145F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.9262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.6993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.848F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.4296F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5275F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.3213F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition ground_to_fly = AnimationDefinition.Builder.withLength(2.4F)
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-91.0992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-70.1978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.44F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7F, KeyframeAnimations.posVec(0.0327F, 3.7947F, -0.5753F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.posVec(-0.2852F, 5.9876F, -0.9081F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.75F, KeyframeAnimations.posVec(-0.0189F, 4.8215F, -0.2398F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(32.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.44F, KeyframeAnimations.degreeVec(-53.2981F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-53.2981F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-50.8981F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(-53.2981F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.44F, KeyframeAnimations.degreeVec(-108.1093F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-108.1093F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-105.5093F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(-108.1093F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.44F, KeyframeAnimations.posVec(0.4059F, 3.6103F, -0.509F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7F, KeyframeAnimations.posVec(0.432F, 3.6103F, -0.468F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.posVec(0.4978F, 6.1892F, -0.3712F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.posVec(0.4059F, 3.6103F, -0.509F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.75F, KeyframeAnimations.posVec(0.1948F, 4.733F, -0.2443F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.44F, KeyframeAnimations.degreeVec(56.7361F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(56.7361F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(51.7361F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(56.7361F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.8F, KeyframeAnimations.degreeVec(-3.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.posVec(0.0F, -1.2F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.85F, KeyframeAnimations.posVec(0.0F, 15.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.posVec(0.0F, 2.8F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(37.0529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2296F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-54.8697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2296F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.44F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7F, KeyframeAnimations.posVec(-0.1139F, 2.9986F, -0.0287F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.posVec(-0.0853F, 3.0017F, -0.5664F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2296F, KeyframeAnimations.posVec(-0.0118F, 3.5105F, 0.0148F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.75F, KeyframeAnimations.posVec(-0.0047F, 5.4393F, 0.0075F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-51.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2296F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-2.4754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2296F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-30.2962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2296F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0057F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.44F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7F, KeyframeAnimations.posVec(-0.0197F, 2.7083F, 0.023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.posVec(0.0277F, 2.6001F, 0.0253F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2296F, KeyframeAnimations.posVec(0.0397F, 3.2203F, -0.0105F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44F, KeyframeAnimations.posVec(0.0322F, 5.3447F, -0.0086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.75F, KeyframeAnimations.posVec(0.0196F, 5.3F, -0.0054F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.7F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.degreeVec(-51.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2296F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(7.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1944F, KeyframeAnimations.degreeVec(-1.491F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.879F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1944F, KeyframeAnimations.degreeVec(1.2643F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(5.2677F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4277F, KeyframeAnimations.degreeVec(29.9564F, -34.7422F, -0.6459F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6933F, KeyframeAnimations.degreeVec(21.0F, -31.0F, 5.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2736F, KeyframeAnimations.degreeVec(7.0F, -23.0F, 13.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.54F, KeyframeAnimations.degreeVec(10.0F, -20.0F, 9.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.02F, KeyframeAnimations.degreeVec(8.0F, -14.0F, -50.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.23F, KeyframeAnimations.degreeVec(9.0F, -16.0F, 37.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.4806F, -14.3239F, 19.0361F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.46F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7422F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 12.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2736F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 19.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.68F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -18.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.07F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.23F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 65.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.0277F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1944F, KeyframeAnimations.degreeVec(-13.0195F, -0.5957F, 0.0777F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(7.2319F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1944F, KeyframeAnimations.degreeVec(3.4973F, -0.05F, 0.007F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(1.2998F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1944F, KeyframeAnimations.degreeVec(6.6557F, -0.0183F, 0.0003F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-0.3989F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1944F, KeyframeAnimations.degreeVec(5.558F, -0.0091F, -0.0099F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.0182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1944F, KeyframeAnimations.degreeVec(1.044F, -0.0174F, -0.0178F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-3.2357F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4277F, KeyframeAnimations.degreeVec(30.6817F, 37.7552F, 0.5318F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6933F, KeyframeAnimations.degreeVec(21.0F, 31.0F, -5.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2736F, KeyframeAnimations.degreeVec(7.0F, 23.0F, -13.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.54F, KeyframeAnimations.degreeVec(10.0F, 20.0F, -9.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.02F, KeyframeAnimations.degreeVec(8.0F, 14.0F, 50.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.23F, KeyframeAnimations.degreeVec(9.0F, 16.0F, -37.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.4806F, 14.3239F, -19.0361F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.46F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7422F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -12.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2736F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -19.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.68F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 18.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.07F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.23F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -65.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -64.0277F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(1.3F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1724F, KeyframeAnimations.degreeVec(-5.5017F, 0.0099F, -0.1238F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(1.5479F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.9489F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail11", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(2.0302F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail12", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(2.7072F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1504F, KeyframeAnimations.degreeVec(-0.7145F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.3452F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-0.9262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.0131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.6993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.848F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.4296F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-1.5275F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4F, KeyframeAnimations.degreeVec(-0.3213F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition idle = AnimationDefinition.Builder.withLength(2.667F).looping()
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-93.276F, 1.7044F, -3.2482F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1736F, KeyframeAnimations.degreeVec(-93.3049F, 1.707F, -3.244F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.527F, KeyframeAnimations.degreeVec(-92.2153F, 1.3889F, -2.4377F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(-70.31F, -2.4235F, -15.9072F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4867F, KeyframeAnimations.degreeVec(-72.3591F, -3.0179F, -15.6542F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0936F, KeyframeAnimations.degreeVec(-72.2381F, -3.0179F, -15.6476F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.02F, KeyframeAnimations.posVec(-0.1291F, 3.7284F, -1.3795F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.08F, KeyframeAnimations.posVec(-0.2037F, 3.6958F, -2.0842F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4934F, KeyframeAnimations.posVec(-0.0229F, 3.768F, -0.5408F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1003F, KeyframeAnimations.posVec(-0.0201F, 3.7641F, -0.5488F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5803F, KeyframeAnimations.posVec(0.1109F, 3.961F, 1.0773F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.647F, KeyframeAnimations.posVec(0.0458F, 3.8983F, 0.3785F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(35.8319F, -0.0681F, 0.0021F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4867F, KeyframeAnimations.degreeVec(36.619F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0803F, KeyframeAnimations.degreeVec(36.4819F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5003F, KeyframeAnimations.degreeVec(38.0852F, -0.0617F, 0.0019F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5134F, KeyframeAnimations.degreeVec(-53.0959F, 0.0007F, 0.572F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.2736F, KeyframeAnimations.degreeVec(-53.2624F, -0.0052F, 0.5613F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1267F, KeyframeAnimations.degreeVec(-120.5491F, 3.5689F, 2.2921F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4334F, KeyframeAnimations.degreeVec(-107.7451F, 4.2333F, 2.5597F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5934F, KeyframeAnimations.degreeVec(-107.5216F, 4.2333F, 2.5474F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.2736F, KeyframeAnimations.degreeVec(-107.9697F, 4.2433F, 2.5672F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5537F, KeyframeAnimations.degreeVec(-119.8636F, 4.9237F, 2.8773F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.02F, KeyframeAnimations.posVec(-0.0491F, 3.6134F, 0.2161F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1F, KeyframeAnimations.posVec(-0.063F, 3.6813F, 0.8727F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5667F, KeyframeAnimations.posVec(0.3893F, 3.6302F, -0.4965F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1736F, KeyframeAnimations.posVec(0.393F, 3.6293F, -0.5003F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.587F, KeyframeAnimations.posVec(0.1568F, 3.5256F, -1.7469F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(73.0952F, 1.212F, 0.2379F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2067F, KeyframeAnimations.degreeVec(67.9848F, 1.2032F, 0.2515F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7334F, KeyframeAnimations.degreeVec(55.9681F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1869F, KeyframeAnimations.degreeVec(56.3154F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.527F, KeyframeAnimations.degreeVec(78.0032F, 1.1541F, 0.3282F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.3335F, KeyframeAnimations.posVec(0.0F, 0.68F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(31.5582F, 0.5937F, -19.0529F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4867F, KeyframeAnimations.degreeVec(34.1F, 0.6717F, -21.3338F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0936F, KeyframeAnimations.degreeVec(33.9472F, 0.6698F, -21.3344F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.507F, KeyframeAnimations.degreeVec(37.4377F, 0.756F, -23.4207F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(-62.9335F, -12.9812F, -2.604F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4934F, KeyframeAnimations.degreeVec(-57.6645F, -14.5004F, -2.7732F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1003F, KeyframeAnimations.degreeVec(-57.7096F, -14.5004F, -2.777F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.507F, KeyframeAnimations.degreeVec(-52.4776F, -15.8935F, -2.8976F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0267F, KeyframeAnimations.posVec(0.2689F, 3.5949F, 1.7159F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1067F, KeyframeAnimations.posVec(0.4042F, 3.8204F, 2.4793F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2002F, KeyframeAnimations.posVec(0.1264F, 3.0289F, 0.2261F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.587F, KeyframeAnimations.posVec(-0.374F, 1.8797F, -2.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.647F, KeyframeAnimations.posVec(-0.22F, 2.4105F, -1.3857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(-39.8221F, -0.002F, 6.4004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4867F, KeyframeAnimations.degreeVec(-45.7619F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0936F, KeyframeAnimations.degreeVec(-45.5065F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.507F, KeyframeAnimations.degreeVec(-52.8884F, 0.0402F, 7.8862F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.6137F, KeyframeAnimations.degreeVec(-53.9159F, 0.0434F, 7.9971F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4734F, KeyframeAnimations.degreeVec(-5.4047F, -0.353F, 0.5101F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0536F, KeyframeAnimations.degreeVec(-5.6516F, -0.3499F, 0.5111F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5003F, KeyframeAnimations.degreeVec(-4.3814F, -0.2894F, 0.4166F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.16F, KeyframeAnimations.degreeVec(-29.7328F, 2.8791F, 1.1539F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-33.1362F, 3.1118F, 1.2065F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1736F, KeyframeAnimations.degreeVec(-33.0911F, 3.1118F, 1.2026F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.527F, KeyframeAnimations.degreeVec(-36.3657F, 3.3655F, 1.2222F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0533F, KeyframeAnimations.posVec(-0.051F, 1.8239F, -1.3719F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.posVec(0.0242F, 2.487F, -0.3823F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0868F, KeyframeAnimations.posVec(0.0538F, 2.6825F, -0.1548F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.547F, KeyframeAnimations.posVec(0.1536F, 3.5233F, 1.425F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.6403F, KeyframeAnimations.posVec(0.1181F, 3.2986F, 1.0088F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.16F, KeyframeAnimations.degreeVec(-48.614F, -0.0333F, -0.6599F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5801F, KeyframeAnimations.degreeVec(-44.8804F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1803F, KeyframeAnimations.degreeVec(-45.1555F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.527F, KeyframeAnimations.degreeVec(-43.216F, -0.0119F, -0.6107F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6002F, KeyframeAnimations.degreeVec(0.3314F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4601F, KeyframeAnimations.degreeVec(31.5541F, -33.6385F, 0.8568F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0069F, KeyframeAnimations.degreeVec(31.8343F, -34.1789F, 1.6976F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4803F, KeyframeAnimations.degreeVec(31.2933F, -33.622F, 0.4569F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6002F, KeyframeAnimations.degreeVec(0.0F, -0.8048F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(-24.8732F, -1.0245F, 0.2308F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4867F, KeyframeAnimations.degreeVec(-23.4848F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1003F, KeyframeAnimations.degreeVec(-23.6413F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(5.0847F, -0.0977F, 0.0001F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4934F, KeyframeAnimations.degreeVec(4.3067F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1003F, KeyframeAnimations.degreeVec(4.3536F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(9.3835F, -0.0275F, -0.0073F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4934F, KeyframeAnimations.degreeVec(9.0426F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0869F, KeyframeAnimations.degreeVec(9.1121F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4934F, KeyframeAnimations.degreeVec(8.0769F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0936F, KeyframeAnimations.degreeVec(8.0974F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.14F, KeyframeAnimations.degreeVec(2.829F, -0.0032F, -0.0356F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4934F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1667F, KeyframeAnimations.degreeVec(32.7773F, 35.2378F, -0.2194F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5867F, KeyframeAnimations.degreeVec(32.737F, 35.9136F, -0.7345F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.1803F, KeyframeAnimations.degreeVec(32.7995F, 36.0342F, -0.9221F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.527F, KeyframeAnimations.degreeVec(32.2716F, 35.8652F, -0.0549F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6002F, KeyframeAnimations.degreeVec(0.0F, 0.8048F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4867F, KeyframeAnimations.degreeVec(-6.1833F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0603F, KeyframeAnimations.degreeVec(-6.1339F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.667F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition left_tail_sweep = AnimationDefinition.Builder.withLength(2.0F)
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2725F, KeyframeAnimations.degreeVec(-80.7588F, -0.8776F, -2.0522F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5275F, KeyframeAnimations.degreeVec(-69.6449F, 5.9145F, -4.3271F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.325F, KeyframeAnimations.degreeVec(-143.2809F, -36.2276F, 6.7087F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-131.205F, -25.4466F, -4.117F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.505F, KeyframeAnimations.degreeVec(-145.0011F, -19.0109F, -1.9244F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.115F, KeyframeAnimations.posVec(-0.3267F, 3.7171F, -0.4676F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.325F, KeyframeAnimations.posVec(-1.4918F, -8.6665F, -0.8377F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.505F, KeyframeAnimations.posVec(-0.3454F, -10.0171F, 0.6425F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.37F, KeyframeAnimations.degreeVec(81.485F, -0.9373F, -0.2853F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.505F, KeyframeAnimations.degreeVec(74.2647F, -0.2737F, -0.0824F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(-138.3974F, -35.1192F, 7.8391F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5325F, KeyframeAnimations.degreeVec(-116.8786F, -12.0683F, 1.5097F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3125F, KeyframeAnimations.degreeVec(-60.4086F, 34.1865F, 23.2418F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5025F, KeyframeAnimations.degreeVec(-77.9436F, 23.4981F, 10.0904F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2525F, KeyframeAnimations.posVec(-4.5419F, -0.9835F, -16.5496F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5475F, KeyframeAnimations.posVec(3.6287F, -12.2113F, -13.8414F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8425F, KeyframeAnimations.posVec(9.8992F, -18.8259F, -9.8201F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.515F, KeyframeAnimations.posVec(9.091F, -9.403F, -5.4211F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3125F, KeyframeAnimations.degreeVec(51.9562F, -23.5802F, -8.8962F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.445F, KeyframeAnimations.degreeVec(62.1093F, -11.7557F, -3.2539F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4175F, KeyframeAnimations.degreeVec(27.1303F, -11.8382F, -48.836F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4425F, KeyframeAnimations.degreeVec(-11.663F, -7.2824F, 6.7007F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.145F, KeyframeAnimations.degreeVec(-65.6194F, -11.2513F, 1.0106F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(-73.5479F, -18.0448F, 8.4523F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(7.8635F, -26.313F, -4.6089F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6725F, KeyframeAnimations.degreeVec(-25.7626F, -14.7356F, 0.6089F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.11F, KeyframeAnimations.posVec(-0.411F, 7.7954F, 2.8419F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3325F, KeyframeAnimations.posVec(-2.1836F, 13.6012F, 18.6579F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5925F, KeyframeAnimations.posVec(-1.1899F, -3.1603F, 3.5687F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5325F, KeyframeAnimations.posVec(-6.3346F, -2.4244F, -2.5804F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4175F, KeyframeAnimations.degreeVec(-65.5934F, -38.238F, 27.9477F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(-94.9696F, 12.2914F, -18.9487F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.64F, KeyframeAnimations.degreeVec(-71.2201F, 3.256F, -2.338F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2725F, KeyframeAnimations.degreeVec(18.6914F, -0.4783F, 12.715F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4425F, KeyframeAnimations.degreeVec(-54.2954F, 21.0683F, 2.2505F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5975F, KeyframeAnimations.degreeVec(-48.1771F, 14.0313F, -5.2121F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2075F, KeyframeAnimations.posVec(-0.2052F, 4.6489F, 1.5905F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5325F, KeyframeAnimations.posVec(0.4451F, 2.669F, 5.0977F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5675F, KeyframeAnimations.posVec(-0.2716F, 7.8806F, 6.4671F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.005F, KeyframeAnimations.posVec(0.7354F, 9.644F, 4.2729F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6675F, KeyframeAnimations.posVec(-0.1356F, 8.8367F, 1.1948F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3F, KeyframeAnimations.degreeVec(-47.4995F, 20.7208F, -9.8031F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.125F, KeyframeAnimations.degreeVec(-48.0504F, 29.336F, -18.5499F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3075F, KeyframeAnimations.degreeVec(36.8175F, -30.676F, 3.825F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(61.2441F, 14.0094F, -10.0612F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.degreeVec(21.636F, 70.939F, 7.3953F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3025F, KeyframeAnimations.degreeVec(32.8494F, -37.1081F, 2.6718F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4675F, KeyframeAnimations.degreeVec(35.2979F, -42.0823F, 11.6727F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4175F, KeyframeAnimations.degreeVec(-10.7225F, -18.9257F, 6.8144F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.degreeVec(41.2366F, -52.6089F, -52.3017F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.23F, KeyframeAnimations.degreeVec(38.3439F, -44.1814F, -43.9576F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.posVec(0.0F, 0.0F, 7.6708F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.525F, KeyframeAnimations.degreeVec(0.535F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30.2461F, 21.7012F, -2.4526F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.495F, KeyframeAnimations.degreeVec(-14.987F, 7.0422F, -0.7951F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-29.4862F, 20.8301F, -2.5169F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4925F, KeyframeAnimations.degreeVec(-13.5739F, 6.8103F, -0.8225F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.455F, KeyframeAnimations.degreeVec(1.5068F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5425F, KeyframeAnimations.degreeVec(34.1981F, 53.7605F, -15.6551F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.535F, KeyframeAnimations.degreeVec(31.2554F, 41.0857F, -15.774F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(7.5192F, 14.6613F, -6.332F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(7.0F, -7.0F, -9.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(19.0012F, -29.5018F, -9.5012F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.degreeVec(19.9988F, -30.9982F, -10.4988F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.275F, KeyframeAnimations.degreeVec(-27.0923F, 22.1452F, -11.5488F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7075F, KeyframeAnimations.degreeVec(-54.4617F, -30.9417F, -3.812F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5075F, KeyframeAnimations.degreeVec(-36.6054F, -5.0052F, -0.039F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.235F, KeyframeAnimations.degreeVec(0.588F, 5.8487F, 3.1621F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.degreeVec(7.2554F, -45.4075F, -24.9899F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2875F, KeyframeAnimations.degreeVec(3.0141F, 1.1487F, 6.5159F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6625F, KeyframeAnimations.degreeVec(18.9141F, -48.2769F, -24.1276F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.125F, KeyframeAnimations.degreeVec(7.2144F, -51.5513F, -23.5986F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.47F, KeyframeAnimations.degreeVec(4.7686F, -30.7583F, -14.081F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.285F, KeyframeAnimations.degreeVec(5.6921F, -20.8214F, -8.1362F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.575F, KeyframeAnimations.degreeVec(11.7F, -42.7982F, -16.724F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.425F, KeyframeAnimations.degreeVec(2.5166F, -35.3322F, -12.707F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.47F, KeyframeAnimations.degreeVec(1.6583F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4725F, KeyframeAnimations.degreeVec(1.5131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4725F, KeyframeAnimations.degreeVec(2.3226F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4725F, KeyframeAnimations.degreeVec(2.5496F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition right_tail_sweep = AnimationDefinition.Builder.withLength(2.0F)
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(-138.3974F, 35.1192F, -7.8391F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.54F, KeyframeAnimations.degreeVec(-118.5909F, 11.775F, -1.5246F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4525F, KeyframeAnimations.degreeVec(-62.6043F, -34.0446F, -22.5015F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.54F, KeyframeAnimations.degreeVec(-76.6685F, -21.6778F, -10.1337F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2375F, KeyframeAnimations.posVec(3.2144F, -3.3722F, -13.9403F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.84F, KeyframeAnimations.posVec(-11.4984F, -19.2897F, -7.5749F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.515F, KeyframeAnimations.posVec(-9.8008F, -10.1502F, -3.4464F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4F, KeyframeAnimations.degreeVec(52.7362F, 22.6687F, 8.4609F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5125F, KeyframeAnimations.degreeVec(61.418F, 10.4466F, 2.7596F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-93.9203F, 1.9332F, 3.154F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.325F, KeyframeAnimations.degreeVec(-143.2809F, 36.2276F, -6.7087F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-131.205F, 25.4466F, 4.117F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(-147.6907F, 25.1457F, 4.2833F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5475F, KeyframeAnimations.degreeVec(-145.2672F, 17.987F, 1.3805F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.32F, KeyframeAnimations.posVec(0.768F, -7.3591F, -3.598F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.445F, KeyframeAnimations.posVec(0.2252F, -9.9642F, -1.3501F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3475F, KeyframeAnimations.degreeVec(81.5952F, 0.9502F, 0.2892F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.505F, KeyframeAnimations.degreeVec(76.5924F, 0.3228F, 0.1028F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.265F, KeyframeAnimations.degreeVec(20.4985F, 0.4755F, -13.521F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4575F, KeyframeAnimations.degreeVec(1.7636F, -7.887F, 0.0432F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.435F, KeyframeAnimations.degreeVec(-54.295F, -20.972F, -2.26F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.565F, KeyframeAnimations.degreeVec(-48.2782F, -17.8445F, 4.9938F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1775F, KeyframeAnimations.posVec(0.1943F, 5.1412F, 1.0955F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5325F, KeyframeAnimations.posVec(-0.4889F, 2.8362F, 4.7386F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5675F, KeyframeAnimations.posVec(0.2322F, 8.0418F, 6.1754F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.08F, KeyframeAnimations.posVec(-0.6084F, 9.9103F, 4.1886F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6625F, KeyframeAnimations.posVec(-0.1278F, 5.1291F, 0.7334F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.435F, KeyframeAnimations.degreeVec(-47.5705F, -22.1838F, 11.2576F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.555F, KeyframeAnimations.degreeVec(-51.84F, -13.0705F, 9.4609F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4175F, KeyframeAnimations.degreeVec(27.1303F, 11.8382F, 48.836F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(-21.8116F, 0.0573F, -16.8309F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(-68.445F, 17.3128F, -8.5705F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2675F, KeyframeAnimations.degreeVec(-67.7601F, 17.5814F, -9.9839F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4175F, KeyframeAnimations.degreeVec(-42.462F, 13.8741F, -18.7684F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(7.8635F, 26.313F, 4.6089F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5075F, KeyframeAnimations.degreeVec(-11.5234F, 13.2567F, 0.2415F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.posVec(1.2788F, 8.4135F, 11.742F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3325F, KeyframeAnimations.posVec(2.4667F, 15.7019F, 18.9073F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5925F, KeyframeAnimations.posVec(1.166F, -3.3092F, 3.5239F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.posVec(1.452F, -4.6756F, 1.6018F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5325F, KeyframeAnimations.posVec(6.5008F, -0.2796F, -2.1998F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.875F, KeyframeAnimations.posVec(0.3089F, 4.4514F, 0.058F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4175F, KeyframeAnimations.degreeVec(-65.5934F, 38.238F, -27.9477F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(-94.9696F, -12.2914F, 18.9487F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1975F, KeyframeAnimations.degreeVec(-92.1255F, -10.3875F, 17.0496F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3075F, KeyframeAnimations.degreeVec(36.8175F, 30.676F, -3.825F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(61.2441F, -14.0094F, 10.0612F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.degreeVec(21.636F, -70.939F, -7.3953F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.77F, KeyframeAnimations.degreeVec(1.9346F, -6.3575F, -0.6636F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5425F, KeyframeAnimations.degreeVec(34.1981F, -53.7605F, 15.6551F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.535F, KeyframeAnimations.degreeVec(31.1731F, -40.8599F, 15.7878F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.295F, KeyframeAnimations.degreeVec(-14.1786F, 13.0803F, -4.8361F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4175F, KeyframeAnimations.degreeVec(-10.7225F, 18.9257F, -6.8144F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.degreeVec(41.2366F, 52.6089F, 52.3017F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.23F, KeyframeAnimations.degreeVec(38.3439F, 44.1814F, 43.9576F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.7725F, KeyframeAnimations.degreeVec(-2.5305F, 4.5464F, 4.3671F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.posVec(0.0F, 0.0F, 7.6708F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.525F, KeyframeAnimations.degreeVec(0.535F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30.2461F, -21.7012F, 2.4526F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.495F, KeyframeAnimations.degreeVec(-14.987F, -7.0432F, 0.7968F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(-29.4862F, -20.8301F, 2.5169F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4925F, KeyframeAnimations.degreeVec(-13.5739F, -6.8136F, 0.8236F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.455F, KeyframeAnimations.degreeVec(1.5068F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.33F, KeyframeAnimations.degreeVec(32.9098F, 37.2352F, -2.8906F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.47F, KeyframeAnimations.degreeVec(35.3085F, 42.1151F, -11.6701F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(7.5192F, -14.6574F, 6.332F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5F, KeyframeAnimations.degreeVec(7.0F, 7.0F, 9.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6675F, KeyframeAnimations.degreeVec(19.0012F, 29.5018F, 9.5012F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.degreeVec(19.9988F, 30.9982F, 10.4988F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.475F, KeyframeAnimations.degreeVec(11.2476F, 17.4315F, 5.905F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.275F, KeyframeAnimations.degreeVec(-27.0923F, -22.1542F, 11.5266F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7075F, KeyframeAnimations.degreeVec(-54.4617F, 30.9417F, 3.812F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.51F, KeyframeAnimations.degreeVec(-36.4362F, 4.9485F, 0.0379F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.235F, KeyframeAnimations.degreeVec(0.588F, -5.8487F, -3.1621F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0825F, KeyframeAnimations.degreeVec(7.2554F, 45.4075F, 24.9899F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.77F, KeyframeAnimations.degreeVec(0.7134F, 4.0501F, 2.2312F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2875F, KeyframeAnimations.degreeVec(3.0141F, -1.1487F, -6.5159F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6625F, KeyframeAnimations.degreeVec(18.9141F, 48.2769F, 24.1276F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.125F, KeyframeAnimations.degreeVec(7.2144F, 51.5513F, 23.5986F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.47F, KeyframeAnimations.degreeVec(4.7686F, 30.7583F, 14.081F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.285F, KeyframeAnimations.degreeVec(5.6921F, 20.8214F, 8.1362F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.575F, KeyframeAnimations.degreeVec(11.7F, 42.7982F, 16.724F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.425F, KeyframeAnimations.degreeVec(2.5166F, 35.3322F, 12.707F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.51F, KeyframeAnimations.degreeVec(2.1864F, 28.4876F, 10.245F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.47F, KeyframeAnimations.degreeVec(1.6583F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4725F, KeyframeAnimations.degreeVec(1.5131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4725F, KeyframeAnimations.degreeVec(2.3226F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4725F, KeyframeAnimations.degreeVec(2.5496F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();

	public static final AnimationDefinition walk = AnimationDefinition.Builder.withLength(1.333F).looping()
			.addAnimation("back_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-105.3898F, 4.8538F, -10.5169F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-20.1279F, 0.0176F, -0.4509F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-64.0F, 0.5F, 3.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-87.271F, 0.0852F, 0.6093F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-93.4992F, 1.7244F, -3.2152F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-49.6652F, 2.5493F, -17.8305F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-120.0583F, -14.9092F, -7.4483F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-129.082F, -3.5943F, -8.6829F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-84.9145F, -5.934F, -14.5512F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-72.7978F, -3.0179F, -15.6784F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.posVec(-0.1236F, 1.1386F, -0.3056F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.292F, KeyframeAnimations.posVec(-0.0841F, 4.7366F, -0.3562F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3545F, KeyframeAnimations.posVec(-0.051F, 6.1166F, -0.3846F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4169F, KeyframeAnimations.posVec(-0.0338F, 5.4227F, -0.4093F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4793F, KeyframeAnimations.posVec(-0.0148F, 2.7747F, -0.4595F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7187F, KeyframeAnimations.posVec(0.0004F, 3.0671F, -0.5122F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.posVec(0.0F, 0.1074F, -0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.958F, KeyframeAnimations.posVec(-0.0019F, 2.0735F, -0.5182F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0621F, KeyframeAnimations.posVec(-0.0108F, 1.7931F, -0.5683F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2913F, KeyframeAnimations.posVec(-0.0232F, 4.3006F, -0.5365F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.posVec(-0.0393F, 3.7947F, -0.4996F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(25.8149F, -0.0963F, 0.003F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(95.9392F, -0.0051F, 0.0051F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(60.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(37.0488F, -0.0647F, 0.002F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-64.3999F, 0.881F, 2.5704F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-85.7309F, -0.0272F, 0.9345F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-104.5F, 5.0F, 5.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-63.1749F, -0.4879F, -0.5203F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-63.596F, -0.0174F, 0.5421F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-128.8267F, -1.7001F, 0.0179F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-85.3287F, 6.2196F, 12.8444F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-50.9544F, -1.7204F, 11.1344F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-120.3055F, 7.3412F, 3.9217F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-123.2346F, 4.2333F, 2.5798F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.posVec(-0.0648F, 0.6021F, -0.6363F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.292F, KeyframeAnimations.posVec(-0.0438F, 4.3227F, -0.6211F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3545F, KeyframeAnimations.posVec(-0.0312F, 5.8076F, -0.6135F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4169F, KeyframeAnimations.posVec(-0.0172F, 5.1925F, -0.5965F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4793F, KeyframeAnimations.posVec(0.0388F, 2.7529F, -0.5407F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7187F, KeyframeAnimations.posVec(0.0402F, 2.8338F, -0.4898F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.posVec(0.0F, -0.4511F, -0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.958F, KeyframeAnimations.posVec(0.0032F, 1.6367F, -0.4602F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0621F, KeyframeAnimations.posVec(0.0207F, 1.5275F, -0.3908F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2913F, KeyframeAnimations.posVec(0.0348F, 4.1458F, -0.4843F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.posVec(0.0189F, 3.5788F, -0.5086F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("back_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(59.1756F, 1.4538F, -0.1397F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(41.4134F, -0.0128F, 0.0005F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(26.5F, 1.0F, -0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(94.1979F, 1.0412F, 0.5045F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(82.1593F, 1.183F, 0.2831F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(5.8792F, -0.1147F, 0.0087F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(3.1166F, 0.0049F, 0.4959F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-11.5F, 3.5F, -2.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(49.7243F, 1.0943F, -32.5091F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(34.6529F, 0.6787F, -21.3313F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-108.5714F, -0.2715F, -1.3229F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-56.4169F, 3.0173F, 0.5271F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-0.5133F, 0.8968F, 0.9224F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-30.703F, -21.9535F, -3.5071F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-57.4697F, -14.5004F, -2.7563F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1253F, KeyframeAnimations.posVec(0.1593F, 4.2442F, -0.0317F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.posVec(0.1991F, 0.7834F, 0.113F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3441F, KeyframeAnimations.posVec(0.0938F, 4.4945F, 0.0748F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4273F, KeyframeAnimations.posVec(0.0452F, 5.6362F, 0.0554F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5834F, KeyframeAnimations.posVec(0.0097F, 4.5254F, 0.0278F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6979F, KeyframeAnimations.posVec(0.0059F, 1.3501F, 0.023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7915F, KeyframeAnimations.posVec(0.0012F, 3.2251F, 0.013F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.posVec(0.0F, 1.4263F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0101F, KeyframeAnimations.posVec(0.0573F, 4.8087F, -0.0679F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1349F, KeyframeAnimations.posVec(-0.0698F, 6.0218F, 0.0291F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.posVec(-0.0098F, 2.9986F, 0.0156F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_left_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(17.234F, -0.1861F, -0.0836F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-31.2948F, 0.4911F, -0.4844F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-73.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-80.164F, 0.128F, 10.9778F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-46.6842F, 0.02F, 7.1755F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_foot", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-10.4668F, -1.0966F, 1.4719F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(47.0381F, -1.0465F, 46.4587F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(14.0F, 0.0F, 0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-1.9466F, 0.0263F, 0.0027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-4.8754F, -0.3597F, 0.5077F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-0.4731F, 0.7354F, 0.851F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3753F, KeyframeAnimations.degreeVec(-18.5451F, -4.8866F, 27.9179F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-43.2863F, -8.265F, 59.1115F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7291F, KeyframeAnimations.degreeVec(-68.6478F, -1.0483F, 26.6727F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-95.3289F, 8.071F, -1.2394F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-49.8793F, 4.3565F, 1.3611F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-32.8962F, 3.1118F, 1.1857F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.1253F, KeyframeAnimations.posVec(0.0781F, 3.9013F, -0.0873F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.posVec(0.0943F, 0.3045F, -0.0796F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.3441F, KeyframeAnimations.posVec(0.1035F, 4.3136F, -0.0646F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4689F, KeyframeAnimations.posVec(0.0484F, 5.5192F, -0.0596F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5834F, KeyframeAnimations.posVec(0.0172F, 4.3221F, -0.0122F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6979F, KeyframeAnimations.posVec(0.0356F, 1.1947F, -0.0078F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.7915F, KeyframeAnimations.posVec(0.006F, 2.7729F, 0.1632F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.posVec(0.0F, 1.0075F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0101F, KeyframeAnimations.posVec(-0.0237F, 4.6631F, 0.014F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1349F, KeyframeAnimations.posVec(-0.035F, 5.8141F, 0.0307F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.posVec(-0.0344F, 5.309F, 0.0431F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.posVec(0.0408F, 2.7083F, -0.0112F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("front_right_shin", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-72.53F, -0.1276F, -0.8764F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-72.2412F, -43.0146F, -24.6784F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-3.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-32.2222F, 0.0316F, -0.5106F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-46.0777F, -0.0231F, -0.6364F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(33.4553F, -31.5719F, 2.0529F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(30.3667F, -34.5058F, -0.3128F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(33.5F, -31.0F, 2.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(30.3734F, -34.3644F, -0.3243F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(31.4328F, -33.4045F, 0.4929F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-37.4573F, -3.0388F, 1.3058F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-15.4954F, 0.1902F, -0.4194F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-31.5098F, -0.8118F, -0.2311F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-15.979F, 0.3974F, -0.5282F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-23.362F, -0.7838F, 0.1023F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(12.4801F, -0.3646F, -0.0762F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(6.3139F, -0.0019F, 0.0419F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(7.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-0.1505F, 0.0907F, 0.054F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(4.1912F, -0.0658F, 0.0092F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(13.4572F, -0.0564F, -0.0712F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(6.0137F, -0.0119F, 0.0222F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(11.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(6.4878F, -0.007F, 0.0378F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(8.8834F, -0.024F, 0.0004F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(11.4541F, 0.0968F, -0.1001F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(0.1686F, -0.0279F, 0.0104F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(10.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(6.1154F, -0.069F, 0.0325F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(7.9505F, -0.012F, -0.0131F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("neck5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(6.4553F, 0.1616F, -0.1378F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(0.2705F, -0.0538F, 0.0071F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(6.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(0.2689F, -0.1195F, 0.0365F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(2.3955F, -0.0229F, -0.0234F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(35.0535F, 32.4282F, -0.972F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(31.2149F, 36.9789F, 0.3588F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(35.0F, 33.0F, -1.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(31.2027F, 37.1204F, 0.3526F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(32.5264F, 35.5075F, -0.1027F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(0.0F, -0.0522F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("root", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2192F, KeyframeAnimations.degreeVec(-4.971F, -0.4092F, -0.6173F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5522F, KeyframeAnimations.degreeVec(-7.1444F, 0.0049F, 0.0359F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8852F, KeyframeAnimations.degreeVec(-5.0F, 0.5F, -0.5F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2182F, KeyframeAnimations.degreeVec(-7.1237F, 0.2342F, 0.075F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.333F, KeyframeAnimations.degreeVec(-6.3837F, 0.013F, -0.163F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail10", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.addAnimation("tail9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
			))
			.build();
}