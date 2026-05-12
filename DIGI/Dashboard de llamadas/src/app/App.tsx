import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer, Cell } from 'recharts';
import { Phone, TrendingUp, Clock } from 'lucide-react';

// Datos de ejemplo: llamadas por hora del día
const callData = [
  { hora: '00:00', llamadas: 12 },
  { hora: '01:00', llamadas: 8 },
  { hora: '02:00', llamadas: 5 },
  { hora: '03:00', llamadas: 3 },
  { hora: '04:00', llamadas: 4 },
  { hora: '05:00', llamadas: 7 },
  { hora: '06:00', llamadas: 15 },
  { hora: '07:00', llamadas: 28 },
  { hora: '08:00', llamadas: 45 },
  { hora: '09:00', llamadas: 67 },
  { hora: '10:00', llamadas: 89 },
  { hora: '11:00', llamadas: 92 },
  { hora: '12:00', llamadas: 78 },
  { hora: '13:00', llamadas: 65 },
  { hora: '14:00', llamadas: 71 },
  { hora: '15:00', llamadas: 85 },
  { hora: '16:00', llamadas: 94 },
  { hora: '17:00', llamadas: 88 },
  { hora: '18:00', llamadas: 72 },
  { hora: '19:00', llamadas: 56 },
  { hora: '20:00', llamadas: 42 },
  { hora: '21:00', llamadas: 35 },
  { hora: '22:00', llamadas: 28 },
  { hora: '23:00', llamadas: 18 },
];

export default function App() {
  // Encontrar las horas pico
  const sortedByLlamadas = [...callData].sort((a, b) => b.llamadas - a.llamadas);
  const top3Horas = sortedByLlamadas.slice(0, 3);
  const totalLlamadas = callData.reduce((sum, item) => sum + item.llamadas, 0);
  const maxLlamadas = Math.max(...callData.map(d => d.llamadas));

  return (
    <div className="size-full bg-gradient-to-br from-blue-50 to-indigo-100 p-8 overflow-auto">
      <div className="max-w-7xl mx-auto">
        {/* Encabezado */}
        <div className="mb-8">
          <h1 className="text-4xl font-bold text-gray-800 mb-2 flex items-center gap-3">
            <Phone className="w-10 h-10 text-indigo-600" />
            Dashboard de Llamadas
          </h1>
          <p className="text-gray-600">Análisis de volumen de llamadas por hora del día</p>
        </div>

        {/* Tarjetas de resumen */}
        <div className="grid grid-cols-1 md:grid-cols-4 gap-6 mb-8">
          <div className="bg-white rounded-xl shadow-lg p-6">
            <div className="flex items-center justify-between mb-2">
              <span className="text-gray-500">Total Llamadas</span>
              <Phone className="w-5 h-5 text-blue-500" />
            </div>
            <p className="text-3xl font-bold text-gray-800">{totalLlamadas}</p>
          </div>

          {top3Horas.map((item, index) => (
            <div key={item.hora} className="bg-white rounded-xl shadow-lg p-6">
              <div className="flex items-center justify-between mb-2">
                <span className="text-gray-500">
                  {index === 0 ? '🥇 Hora Pico' : index === 1 ? '🥈 2da Hora' : '🥉 3ra Hora'}
                </span>
                <TrendingUp className="w-5 h-5 text-green-500" />
              </div>
              <p className="text-3xl font-bold text-gray-800">{item.hora}</p>
              <p className="text-sm text-gray-500">{item.llamadas} llamadas</p>
            </div>
          ))}
        </div>

        {/* Gráfico principal */}
        <div className="bg-white rounded-xl shadow-lg p-6">
          <div className="flex items-center gap-2 mb-6">
            <Clock className="w-6 h-6 text-indigo-600" />
            <h2 className="text-2xl font-bold text-gray-800">Distribución de Llamadas por Hora</h2>
          </div>

          <ResponsiveContainer width="100%" height={400}>
            <BarChart data={callData}>
              <CartesianGrid strokeDasharray="3 3" stroke="#e0e0e0" />
              <XAxis
                dataKey="hora"
                tick={{ fill: '#666', fontSize: 12 }}
                angle={-45}
                textAnchor="end"
                height={80}
              />
              <YAxis
                tick={{ fill: '#666', fontSize: 12 }}
                label={{ value: 'Número de Llamadas', angle: -90, position: 'insideLeft', style: { fill: '#666' } }}
              />
              <Tooltip
                contentStyle={{
                  backgroundColor: '#fff',
                  border: '1px solid #ddd',
                  borderRadius: '8px',
                  boxShadow: '0 4px 6px rgba(0,0,0,0.1)'
                }}
                labelStyle={{ fontWeight: 'bold', color: '#333' }}
              />
              <Bar dataKey="llamadas" radius={[8, 8, 0, 0]}>
                {callData.map((entry, index) => (
                  <Cell
                    key={`cell-${index}`}
                    fill={entry.llamadas >= maxLlamadas * 0.8 ? '#4f46e5' : entry.llamadas >= maxLlamadas * 0.5 ? '#818cf8' : '#c7d2fe'}
                  />
                ))}
              </Bar>
            </BarChart>
          </ResponsiveContainer>

          {/* Leyenda de colores */}
          <div className="mt-6 flex items-center justify-center gap-6 text-sm">
            <div className="flex items-center gap-2">
              <div className="w-4 h-4 rounded bg-indigo-600"></div>
              <span className="text-gray-600">Hora Pico (&gt;80%)</span>
            </div>
            <div className="flex items-center gap-2">
              <div className="w-4 h-4 rounded bg-indigo-400"></div>
              <span className="text-gray-600">Alta (&gt;50%)</span>
            </div>
            <div className="flex items-center gap-2">
              <div className="w-4 h-4 rounded bg-indigo-200"></div>
              <span className="text-gray-600">Normal</span>
            </div>
          </div>
        </div>

        {/* Insights */}
        <div className="mt-8 bg-white rounded-xl shadow-lg p-6">
          <h3 className="text-xl font-bold text-gray-800 mb-4">📊 Análisis de Tendencias</h3>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="p-4 bg-blue-50 rounded-lg">
              <p className="font-semibold text-gray-800 mb-2">Horario de Mayor Actividad</p>
              <p className="text-gray-600">El pico de llamadas ocurre entre las 9:00 y 17:00 hrs, con el máximo a las {top3Horas[0].hora}</p>
            </div>
            <div className="p-4 bg-green-50 rounded-lg">
              <p className="font-semibold text-gray-800 mb-2">Horario de Menor Actividad</p>
              <p className="text-gray-600">Las llamadas disminuyen significativamente entre las 00:00 y 06:00 hrs</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}