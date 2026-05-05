#version 150
#moj_import <fog.glsl>

uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;
uniform float power;
uniform vec4 HDRColor;
uniform vec2 ScreenSize;
uniform mat4 U_InverseProjectionMatrix;
uniform float Distance;
uniform sampler2D SamplerSceneDepth;
uniform float alphaMultiplier;

uniform float GameTime;
uniform float windSpeed;
uniform float windIntensity;
uniform float spiralDensity;
uniform sampler2D WindTexture;
uniform float useTexture;

// затемнение по дистанции (свитчи)
uniform float DistanceDarkEnable;   // 0/1
uniform float DistanceDarkStart;    // начало
uniform float DistanceDarkEnd;      // конец
uniform float DistanceDarkStrength; // 0..1
uniform float DistanceDarkPower;    // форма

in float vertexDistance;
in vec2 texCoord0;
in vec4 vertexColor;
in vec3 ViewDir;
in vec3 ViewNormal;
in vec3 ViewPos;

out vec4 fragColor;

const vec3 WIND_COLOR_DARK   = vec3(1.0, 1.0, 1.0);
const vec3 WIND_COLOR_MAIN   = vec3(5.0, 5.0, 5.0);
const vec3 WIND_COLOR_BRIGHT = vec3(5.0, 5.0, 5.0);
const vec3 WIND_COLOR_GLOW   = vec3(1.0, 1.0, 1.0);

// ---- старые функции без изменений
float windSpirals(vec3 worldPos, float time) {
    float radius = length(worldPos.xz);
    float angle = atan(worldPos.z, worldPos.x);
    float height = worldPos.y;
    float spiral1 = sin(angle * 3.0 + height * spiralDensity * 2.0 + time * windSpeed * 2.0);
    float spiral2 = sin(angle * 5.0 - height * spiralDensity * 1.5 + time * windSpeed * 1.5);
    float spiral3 = sin(angle * 7.0 + height * spiralDensity * 3.0 - time * windSpeed * 2.5);
    float radialWave = sin(radius * 8.0 + time * windSpeed);
    float combined = (spiral1 + spiral2 + spiral3) * 0.33 + radialWave * 0.3;
    return combined * 0.5 + 0.5;
}
float windVortex(vec3 worldPos, float time) {
    vec2 center = vec2(0.0, 0.0);
    vec2 pos = worldPos.xz;
    float dist = length(pos - center);
    float angle = atan(pos.y - center.y, pos.x - center.x);
    float vortex = sin(angle * 4.0 + dist * 6.0 + time * windSpeed * 3.0);
    vortex += sin(angle * 2.0 - dist * 4.0 + time * windSpeed * 2.0) * 0.5;
    return vortex * 0.5 + 0.5;
}
float windTurbulence(vec3 worldPos, float time) {
    float turb1 = sin(worldPos.x * 4.0 + worldPos.y * 3.0 + time * windSpeed * 40.5);
    float turb2 = sin(worldPos.z * 5.0 + worldPos.x * 2.0 + time * windSpeed * 40.0);
    float turb3 = sin(worldPos.y * 6.0 + worldPos.z * 3.0 + time * windSpeed * 40.8);
    return (turb1 + turb2 + turb3) * 0.33 * 0.5 + 0.5;
}
float fresnel(vec3 normal, vec3 viewDir, float power) {
    return pow(1.0 - abs(dot(normalize(normal), normalize(viewDir))), power);
}
// ----

void main() {
    vec3 viewDir = -normalize(ViewPos);
    vec4 color = linear_fog(vertexColor * ColorModulator, vertexDistance, FogStart, FogEnd, FogColor);

    vec2 screenUV = gl_FragCoord.xy / ScreenSize;
    float depth = texture(SamplerSceneDepth, screenUV).r;

    vec3 ndc;
    ndc.xy = screenUV * 2.0 - 1.0;
    ndc.z  = depth * 2.0 - 1.0;

    vec4 clipSpacePos  = vec4(ndc, 1.0);
    vec4 viewSpacePos  = U_InverseProjectionMatrix * clipSpacePos;
    viewSpacePos      /= viewSpacePos.w;

    float sceneViewDepth = length(viewSpacePos.xyz);
    float viewDepth      = length(ViewPos);
    float subDist        = sceneViewDepth - viewDepth - Distance;

    float time = GameTime * 0.5;
    vec3 worldPos = ViewPos;

    float spirals    = windSpirals(worldPos, time);
    float vortex     = windVortex(worldPos, time);
    float turbulence = windTurbulence(worldPos, time);

    float windEffect = (spirals * 0.5 + vortex * 0.3 + turbulence * 0.2) * windIntensity;
    windEffect = smoothstep(0.2, 0.8, windEffect);

    float textureEffect = 1.0;
    if (useTexture > 0.5) {
        vec2 animatedUV = screenUV + vec2(sin(time * 0.5), cos(time * 0.3)) * 0.1;
        textureEffect = texture(WindTexture, animatedUV).r;
    }

    float fresnelValue = fresnel(ViewNormal, viewDir, power);

    vec3 baseColor = color.rgb * HDRColor.rgb * HDRColor.a;

    vec3 windColor = mix(WIND_COLOR_DARK, WIND_COLOR_MAIN, windEffect);
    windColor = mix(windColor, WIND_COLOR_BRIGHT, windEffect * 0.8);
    if (windEffect > 0.7) {
        windColor = mix(windColor, WIND_COLOR_GLOW, (windEffect - 0.7) * 3.33);
    }

    vec3 finalColor = mix(baseColor, windColor, 0.8);
    finalColor += fresnelValue * WIND_COLOR_GLOW * 0.5;
    finalColor *= (0.7 + textureEffect * 0.3);

    float magicPulse = sin(time * 2.0) * 0.1 + 0.9;
    finalColor *= magicPulse;

    float baseAlpha  = smoothstep(0.0, 1.0, 1.0 - subDist * 0.5);
    float finalAlpha = (baseAlpha + fresnelValue * 0.4 + windEffect * 0.2) * alphaMultiplier;
    finalAlpha = clamp(finalAlpha, 0.0, 1.0);

    // затемнение по дистанции (опционально)
    if (DistanceDarkEnable > 0.5) {
        float camDist = length(ViewPos);
        float k = smoothstep(DistanceDarkStart, DistanceDarkEnd, camDist);
        k = pow(k, max(0.0001, DistanceDarkPower));
        float dark = clamp(k * clamp(DistanceDarkStrength, 0.0, 1.0), 0.0, 1.0);
        finalColor *= (1.0 - dark);
        // при желании можно затухать и альфу:
        // finalAlpha *= (1.0 - dark * 0.5);
    }

    fragColor = vec4(finalColor, finalAlpha);
}