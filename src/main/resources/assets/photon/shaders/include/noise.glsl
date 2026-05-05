
float hash(vec2 p);


#ifndef OVERRIDE_HASH_METHOD

float hash(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);
}
#define OVERRIDE_HASH_METHOD

#endif

float valueNoise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);

    // 四个角点的随机值
    float a = hash(i);
    float b = hash(i + vec2(1.0, 0.0));
    float c = hash(i + vec2(0.0, 1.0));
    float d = hash(i + vec2(1.0, 1.0));

    // 双线性插值
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(a, b, u.x) + (c - a) * u.y * (1.0 - u.x) + (d - b) * u.x * u.y;
}

vec2 random2(vec2 p);

#ifndef OVERRIDE_RAND2_METHOD

vec2 random2(vec2 p) {
    return fract(
        sin(vec2(
                dot(p, vec2(127.1, 311.7)),
                dot(p, vec2(269.5, 183.3))
            )) * 43758.5453
    );
}
#define OVERRIDE_RAND2_METHOD
#endif

float perlinNoise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);

    // 四个角点的梯度
    vec2 grad00 = random2(i) * 2.0 - 1.0;
    vec2 grad10 = random2(i + vec2(1.0, 0.0)) * 2.0 - 1.0;
    vec2 grad01 = random2(i + vec2(0.0, 1.0)) * 2.0 - 1.0;
    vec2 grad11 = random2(i + vec2(1.0, 1.0)) * 2.0 - 1.0;

    // 距离向量
    vec2 dist00 = f;
    vec2 dist10 = f - vec2(1.0, 0.0);
    vec2 dist01 = f - vec2(0.0, 1.0);
    vec2 dist11 = f - vec2(1.0, 1.0);

    // 点乘
    float dot00 = dot(grad00, dist00);
    float dot10 = dot(grad10, dist10);
    float dot01 = dot(grad01, dist01);
    float dot11 = dot(grad11, dist11);

    // 平滑插值
    vec2 u = f * f * (3.0 - 2.0 * f);

    return mix(
        mix(dot00, dot10, u.x),
        mix(dot01, dot11, u.x),
        u.y
    ) * 0.5 + 0.5; // 映射到 [0,1]
}

float fbm(vec2 p, int octaves) {
    float value = 0.0;
    float amplitude = 0.5;
    float frequency = 1.0;

    for(int i = 0; i < octaves; i++) {
        value += amplitude * perlinNoise(frequency * p);
        amplitude *= 0.5;
        frequency *= 2.0;
    }

    return value;
}