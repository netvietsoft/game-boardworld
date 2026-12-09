precision highp float; // Define float precision
precision highp int;   // Define int precision

uniform sampler2D u_texture;
varying vec4 v_color;
varying vec2 v_texCoords;//between uv,uv2
uniform vec2 uv,uv2;

vec4 GetColor(){
	vec4 col = texture2D(u_texture, v_texCoords);
	if (col.a >= 1.0) return v_color;
	col.a = 0.0;
	return col;
}
void main(){
	gl_FragColor = GetColor();
}