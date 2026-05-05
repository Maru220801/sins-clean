#version 150

in vec2 vUV;
in vec4 vProj;

uniform sampler2D SamplerSceneColor;
uniform sampler2D DistortMap;

// базовые
uniform float Strength; // общий масштаб смещения
uniform float Barrel; // бочкообразная дисторсия
uniform vec2 Center; // 0..1
uniform float BaseAlpha;
uniform float EdgeFade;

// карта шума
uniform float UseDistortMap; // 0/1
uniform float MapTiling;
uniform vec2 MapScroll;
uniform float Time;

// тинт
uniform vec3 TintColor; // 0..1
uniform float TintStrength; // 0..1
uniform float TintMode; // 0=multiply, 1=screen

// волны
uniform float WaveFreq; // 6..18 типично
uniform float WaveSpeed; // 0.5..3.0
uniform float AngleBase; // градусов
uniform float AngleSpeed; // град/сек
uniform float WavesAmount; // 0..1 (доп. множитель к Strength)

out vec4 fragColor;

vec3 applyTint(vec3 baseCol, vec3 tint, float mode, float amount) {
vec3 mul = baseCol * tint;
vec3 screen = 1.0 - (1.0 - baseCol) * (1.0 - tint);
vec3 target = (mode < 0.5) ? mul : screen;
return mix(baseCol, target, clamp(amount, 0.0, 1.0));
}

void main() {
// экранные UV
vec2 uv = vProj.xy / vProj.w;
uv = uv * 0.5 + 0.5;
// линзовая дисторсия
vec2 d = uv - Center;
float r2 = dot(d, d);
vec2 uvLens = uv + d * (Barrel * r2);

// волновое смещение: три волны под разными углами
float a0 = radians(AngleBase + AngleSpeed * Time);
float a1 = a0 + 2.09439510239;  // +120°
float a2 = a0 + 4.18879020479;  // +240°

vec2 dir0  = vec2(cos(a0), sin(a0));
vec2 dir1  = vec2(cos(a1), sin(a1));
vec2 dir2  = vec2(cos(a2), sin(a2));
vec2 perp0 = vec2(-dir0.y, dir0.x);
vec2 perp1 = vec2(-dir1.y, dir1.x);
vec2 perp2 = vec2(-dir2.y, dir2.x);

float ph0 = dot(uv, dir0) * WaveFreq - Time * WaveSpeed;
float ph1 = dot(uv, dir1) * (WaveFreq * 0.9) - Time * (WaveSpeed * 1.15);
float ph2 = dot(uv, dir2) * (WaveFreq * 1.1) - Time * (WaveSpeed * 0.85);

// смещения перпендикулярно направлению волн — как «рефракция»
vec2 offWaves =
      perp0 * sin(ph0) * 1.00
    + perp1 * sin(ph1) * 0.66
    + perp2 * sin(ph2) * 0.40;

// нормировка и общий масштаб
offWaves /= (1.0 + 0.66 + 0.40);
offWaves *= Strength * WavesAmount;

// дополнительный шум с карты (опционально)
vec2 offNoise = vec2(0.0);
if (UseDistortMap > 0.5) {
    vec2 muv = vUV * MapTiling + MapScroll * Time;
    vec2 n = texture(DistortMap, muv).rg * 2.0 - 1.0;
    offNoise = n * (Strength * 0.5);
} else {
    // небольшой процедурный «шумок», если карты нет
    offNoise = vec2(
        sin((uv.y + Time*0.23) * 10.0),
        cos((uv.x + Time*0.19) * 12.0)
    ) * (Strength * 0.25);
}

vec2 finalUV = uvLens + offWaves + offNoise;

// выборка с зажимом в 0..1, чтоб не читали вне экрана
vec2 sampleUV = clamp(finalUV, 0.0, 1.0);
vec3 col = texture(SamplerSceneColor, sampleUV).rgb;

// тинт
col = applyTint(col, TintColor, TintMode, TintStrength);

// плавные края
float e = EdgeFade;
float fx = smoothstep(0.0, e, finalUV.x) * (1.0 - smoothstep(1.0 - e, 1.0, finalUV.x));
float fy = smoothstep(0.0, e, finalUV.y) * (1.0 - smoothstep(1.0 - e, 1.0, finalUV.y));
float edge = (e > 0.0) ? (fx * fy) : 1.0;

fragColor = vec4(col, BaseAlpha * edge);
}