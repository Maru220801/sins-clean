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

in float vertexDistance;
in vec2 texCoord0;
in vec4 vertexColor;
in vec3 ViewDir;     // не используется, но оставлен как есть
in vec3 ViewNormal;
in vec3 ViewPos;

out vec4 fragColor;
 
const vec3 WIND_COLOR_DARK   = vec3(1.0, 1.0, 1.0);
const vec3 WIND_COLOR_MAIN   = vec3(5.0, 5.0, 5.0);
const vec3 WIND_COLOR_BRIGHT = vec3(5.0, 5.0, 5.0);
const vec3 WIND_COLOR_GLOW   = vec3(1.0, 1.0, 1.0);

// ───── старые функции (НЕ МЕНЯЛ)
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
// ────────────────────────────────

// ───── новые функции (добавлены, старые не менял)
mat2 rot2(float a){ float c=cos(a), s=sin(a); return mat2(c,-s,s,c); }

float hash21(vec2 p){
    return fract(sin(dot(p, vec2(127.1,311.7))) * 43758.5453123);
}
vec2 hash22(vec2 p){
    p = vec2(dot(p, vec2(127.1,311.7)),
             dot(p, vec2(269.5,183.3)));
    return -1.0 + 2.0 * fract(sin(p) * 43758.5453123);
}

// Voronoi-edge factor: 0 в центрах ячеек, 1 на границах
float voronoiEdge(vec2 p){
    vec2 i = floor(p);
    vec2 f = fract(p);
    float d1 = 1e9, d2 = 1e9;
    for(int y=-1;y<=1;y++){
        for(int x=-1;x<=1;x++){
            vec2 g = vec2(x,y);
            vec2 r = g + hash22(i+g) - f;
            float d = dot(r,r);
            if(d < d1){ d2 = d1; d1 = d; }
            else if(d < d2){ d2 = d; }
        }
    }
    float e = clamp((sqrt(d2) - sqrt(d1)) * 2.5, 0.0, 1.0);
    return e;
}

// Кольцевая рябь (удар/волна)
float ringRipple(vec3 worldPos, vec3 center, float time, float speed, float freq, float width){
    float r = length(worldPos - center);
    float tri = abs(fract(r*freq - time*speed) - 0.5) * 2.0; // 0 в гребне
    return 1.0 - smoothstep(width, width*1.5, tri);
}

// Бегущая скан-полоса по высоте
float scanBand(float h, float time, float speed, float width, float repeat){
    float p = fract(h*repeat - time*speed);
    float d = abs(p - 0.5) * 2.0;
    return 1.0 - smoothstep(width, width*1.2, d);
}

// Дисперсия по ободку (RGB с разной степенью)
vec3 dispersionRim(vec3 N, vec3 V, float basePower, float amount){
    float f = clamp(1.0 - abs(dot(normalize(N), normalize(V))), 0.0, 1.0);
    return vec3(
        pow(f, basePower + amount*0.60),
        pow(f, basePower + amount*0.40),
        pow(f, basePower + amount*0.20)
    );
}

// Плёночное зерно
float filmGrain(vec2 uv, float t){
    float n = hash21(uv * ScreenSize + vec2(t*37.2, t*17.3));
    return n * 2.0 - 1.0; // -1..1
}

// ACES filmic tonemap
vec3 ACESFilm(vec3 x){
    const float a=2.51; const float b=0.03; const float c=2.43; const float d=0.59; const float e=0.14;
    return clamp((x*(a*x+b))/(x*(c*x+d)+e), 0.0, 1.0);
}
// ────────────────────────────────

// ───── новые параметры (все по умолчанию 0/выключены)
uniform float CellsEnable;       // 0/1 включить "соты"
uniform float CellsScale;        // масштаб сетки
uniform float CellsEdgeAlpha;    // добавка к альфе на границах
uniform float CellsGlow;         // яркость свечения граней
uniform float CellsAnim;         // скорость вращения узора
uniform vec3  CellsColor;        // цвет граней

uniform float ImpactEnable;      // 0/1 включить ударные кольца
uniform vec3  ImpactPos;         // центр удара (в view-space, как и ViewPos)
uniform float ImpactSpeed;       // скорость разбегания
uniform float ImpactFreq;        // частота колец
uniform float ImpactWidth;       // ширина гребня (0..1)
uniform float ImpactStrength;    // мощность добавки
uniform vec3  ImpactColor;       // цвет колец

uniform float ScanEnable;        // 0/1 скан-полоса
uniform float ScanSpeed;
uniform float ScanWidth;
uniform float ScanRepeat;        // полос на высоту
uniform float ScanIntensity;
uniform vec3  ScanColor;

uniform float DispersionEnable;  // 0/1 дисперсионный ободок
uniform float DispersionAmount;  // сила

uniform float TonemapEnable;     // 0/1 ACES
uniform float Exposure;          // экспозиция перед тонмапом

uniform float GrainEnable;       // 0/1 зерно
uniform float GrainAmount;       // 0..1
// ────────────────────────────────

void main() {
    vec3 viewDir = -normalize(ViewPos);
    vec4 color = linear_fog(vertexColor * ColorModulator, vertexDistance, FogStart, FogEnd, FogColor);

    vec2 screenUV = gl_FragCoord.xy / ScreenSize;
    float depth = texture(SamplerSceneDepth, screenUV).r;
    vec3 ndc;
    ndc.xy = screenUV.xy * 2.0 - 1.0;
    ndc.z = depth * 2.0 - 1.0;
    vec4 clipSpacePos = vec4(ndc, 1.0);
    vec4 viewSpacePos = U_InverseProjectionMatrix * clipSpacePos;
    viewSpacePos /= viewSpacePos.w;

    float sceneViewDepth = length(viewSpacePos.xyz);
    float viewDepth = length(ViewPos);
    float subDist = sceneViewDepth - viewDepth - Distance;
    
    float time = GameTime * 0.5;
    vec3 worldPos = ViewPos; // эффект в view-space — оставляю как было
    
    float spirals = windSpirals(worldPos, time);
    float vortex = windVortex(worldPos, time);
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
    
    float baseAlpha = smoothstep(0.0, 1.0, 1.0 - subDist * 0.5);
    float finalAlpha = (baseAlpha + fresnelValue * 0.4 + windEffect * 0.2) * alphaMultiplier;
    finalAlpha = clamp(finalAlpha, 0.0, 1.0);

    // ───── ДОБАВКИ (всё под свитчами, по умолчанию 0 и не влияет)
    if(CellsEnable > 0.5){
        vec2 p = rot2(time * CellsAnim) * (worldPos.xz * max(CellsScale, 0.0001));
        float edge = voronoiEdge(p); // 0..1 (1 — грани)
        finalColor += CellsColor * edge * CellsGlow;
        finalAlpha = clamp(finalAlpha + edge * CellsEdgeAlpha, 0.0, 1.0);
    }

    if(ImpactEnable > 0.5){
        float imp = ringRipple(worldPos, ImpactPos, time, ImpactSpeed, ImpactFreq, ImpactWidth) * ImpactStrength;
        finalColor += ImpactColor * imp;
        finalAlpha = clamp(finalAlpha + imp * 0.3, 0.0, 1.0);
    }

    if(ScanEnable > 0.5){
        float scan = scanBand(worldPos.y, time, ScanSpeed, ScanWidth, max(ScanRepeat, 0.0001)) * ScanIntensity;
        finalColor += ScanColor * scan;
        finalAlpha = clamp(finalAlpha + scan * 0.15, 0.0, 1.0);
    }

    if(DispersionEnable > 0.5){
        vec3 disp = dispersionRim(ViewNormal, viewDir, power, DispersionAmount);
        finalColor += disp * WIND_COLOR_GLOW * DispersionAmount;
    }

    if(GrainEnable > 0.5){
        float g = filmGrain(screenUV, time) * GrainAmount; // -A..A
        finalColor *= 1.0 + g * 0.08;
    }

    if(TonemapEnable > 0.5){
        finalColor = ACESFilm(finalColor * max(Exposure, 0.0001));
    }
    // ─────────────────────────────

    fragColor = vec4(finalColor, finalAlpha);
}