#version 330 core
#moj_import <fog.glsl>
#moj_import <photon:particle.glsl>

uniform sampler2D Sampler2;
uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform int FogShape;
uniform float GameTime;
uniform float shieldPulse;

out float vertexDistance;
out vec2 texCoord0;
out vec4 vertexColor;
out vec3 ViewPos;
out vec3 ViewNormal;
out vec3 ViewDir;

void main() {
    ParticleData data = getParticleData();

    vec3 originalPos = data.Position;
    vec3 normal = normalize(data.Normal);

    float time = GameTime + length(originalPos) * 0.1;
    float pulse = sin(time * 2.0) * shieldPulse * 0.02;

    vec3 finalPos = originalPos + normal * pulse;

    vec4 ViewPos4 = ModelViewMat * vec4(finalPos, 1.0);
    ViewPos = ViewPos4.xyz;
    ViewNormal = normalize(mat3(ModelViewMat) * normal);
    ViewDir = normalize(-ViewPos);

    vertexDistance = fog_distance(ViewPos4.xyz, FogShape);
    texCoord0 = data.UV;
    vertexColor = data.Color * texelFetch(Sampler2, data.LightUV / 16, 0);

    gl_Position = ProjMat * ViewPos4;
}