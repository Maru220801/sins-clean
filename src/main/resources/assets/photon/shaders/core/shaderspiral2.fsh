#version 150
#moj_import <fog.glsl>

uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;
uniform float GameTime;

// управление эффектом
uniform vec2  Center;        // смещение центра в UV [-0.5..0.5]
uniform float RadialFreq;    // количество колец
uniform float RadialSpeed;   // скорость "бега" колец наружу
uniform float NoiseScale;    // масштаб шума
uniform float FlowSpeed;     // скорость выноса шума от центра
uniform float WarpPhase;     // амплитуда фазовой модуляции
uniform float WobbleAmp;     // радиальная извилистость гребня
uniform float CrestWidth;    // толщина/мягкость гребней (0..1)

uniform float EdgeRadius;    // радиус круглой маски (0..0.5)
uniform float EdgeFeather;   // мягкость края

uniform vec3 HighlightColor; // цвет гребней
uniform vec3 ShadowColor;    // цвет впадин
uniform float HDR;
uniform float alphaMultiplier;

in float vertexDistance;
in vec2 uv;
in vec2 local;
in vec4 vertexColor;

out vec4 fragColor;

// градиентный noise + fBm
vec2 h22(vec2 p){
    p = vec2(dot(p, vec2(127.1,311.7)), dot(p, vec2(269.5,183.3)));
    return -1.0 + 2.0*fract(sin(p)*43758.5453123);
}
float gnoise(vec2 p){
    vec2 i = floor(p), f = fract(p);
    vec2 u = f*f*(3.0-2.0*f);
    float a = dot(h22(i+vec2(0,0)), f-vec2(0,0));
    float b = dot(h22(i+vec2(1,0)), f-vec2(1,0));
    float c = dot(h22(i+vec2(0,1)), f-vec2(0,1));
    float d = dot(h22(i+vec2(1,1)), f-vec2(1,1));
    return mix(mix(a,b,u.x), mix(c,d,u.x), u.y);
}
float fbm(vec2 p){
    float v=0.0, a=0.5;
    mat2 m = mat2(0.8,-0.6,0.6,0.8);
    for(int i=0;i<5;i++){
        v += a * gnoise(p);
        p = m * p * 2.0 + 17.0;
        a *= 0.5;
    }
    return v;
}

void main(){
    float t = GameTime;

    // локальные координаты [-0.5..0.5] относительно Центра
    vec2 p = local - Center;
    float r = length(p);
    vec2 dir = (r > 1e-5) ? p / r : vec2(0.0);

    // шум, уносимый наружу от центра:
    // берём статический шум в системе координат, движущейся вдоль dir
    vec2 flowCoord = p * NoiseScale - dir * (t * FlowSpeed);
    float n1 = fbm(flowCoord);
    float n2 = fbm(flowCoord * 2.1 + 13.3);
    float n  = 0.6*n1 + 0.4*n2;               // более богатая структура
    float wobble = (n - 0.5) * 2.0 * WobbleAmp;

    // радиальные бегущие гребни с фазовой модуляцией шумом
    float phase = 6.28318 * (RadialFreq * (r + wobble) - t * RadialSpeed)
                  + 6.28318 * WarpPhase * (n - 0.5);

    float ring = 0.5 + 0.5 * cos(phase);      // 0..1, 1 — гребень
    float stripes = smoothstep(1.0 - CrestWidth, 1.0, ring);

    // круглая маска по краю билборда
    float circle = 1.0 - smoothstep(EdgeRadius, EdgeRadius + EdgeFeather, length(local));

    // итоговая маска
    float mask = stripes * circle;

    // цвет и альфа
    vec3 tint  = ColorModulator.rgb * vertexColor.rgb;
    vec3 color = mix(ShadowColor * tint, HighlightColor * tint, mask) * max(HDR, 0.0);
    float alpha = vertexColor.a * mask * max(alphaMultiplier, 0.0);

    vec4 outCol = vec4(color, alpha);
    fragColor = linear_fog(outCol, vertexDistance, FogStart, FogEnd, FogColor);
}