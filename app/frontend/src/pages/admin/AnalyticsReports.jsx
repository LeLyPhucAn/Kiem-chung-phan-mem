import { useQuery } from '@tanstack/react-query';
import { Sparkles, TrendingUp } from 'lucide-react';
import { adminApi } from '../../api/admin';
import LoadingSpinner from '../../components/ui/LoadingSpinner';
import StatCard from '../../components/ui/StatCard';
import Badge from '../../components/ui/Badge';
import { formatCurrency } from '../../utils/format';

export default function AnalyticsReports() {
  const { data: dashboard, isLoading: l1 } = useQuery({ queryKey: ['admin', 'dashboard'], queryFn: adminApi.getDashboard });
  const { data: analytics, isLoading: l2 } = useQuery({ queryKey: ['admin', 'analytics'], queryFn: adminApi.getAnalytics });

  if (l1 || l2) return <LoadingSpinner />;

  const scalarMetrics = Object.entries(analytics || {}).filter(
    ([, value]) => value === null || (typeof value !== 'object' && !Array.isArray(value))
  );
  const eventCounts = analytics?.eventCountsByType && typeof analytics.eventCountsByType === 'object'
    ? Object.entries(analytics.eventCountsByType)
    : [];
  const topSkills = Array.isArray(analytics?.topSkillsDemanded) ? analytics.topSkillsDemanded : [];

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold text-slate-900">Analytics & Reports</h1>

      {dashboard && (
        <div>
          <h3 className="mb-3 font-semibold text-slate-900">Chỉ số nghiên cứu (Research Metrics)</h3>
          <div className="grid grid-cols-1 gap-4 sm:grid-cols-3">
            <StatCard icon={TrendingUp} label="Tỷ lệ hoàn thành Project" value={`${dashboard.projectSuccessRate ?? 0}%`} color="emerald" />
            <StatCard icon={TrendingUp} label="Tỷ lệ chấp nhận Proposal" value={`${dashboard.proposalAcceptanceRate ?? 0}%`} />
            <StatCard icon={TrendingUp} label="Doanh thu đã giải ngân" value={formatCurrency(dashboard.totalRevenue)} color="purple" />
          </div>
        </div>
      )}

      <div>
        <h3 className="mb-3 flex items-center gap-2 font-semibold text-slate-900">
          <Sparkles size={18} className="text-ai-600" /> Chỉ số Marketplace & AI
        </h3>
        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4">
          {scalarMetrics.map(([key, value]) => (
            <StatCard key={key} label={key.replace(/([A-Z])/g, ' $1').replaceAll('_', ' ').trim()} value={value ?? 0} color="purple" />
          ))}
        </div>
      </div>

      {eventCounts.length > 0 && (
        <div>
          <h3 className="mb-3 font-semibold text-slate-900">Thống kê sự kiện hệ thống</h3>
          <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4">
            {eventCounts.map(([eventType, count]) => (
              <StatCard key={eventType} label={eventType.replaceAll('_', ' ')} value={count} />
            ))}
          </div>
        </div>
      )}

      {topSkills.length > 0 && (
        <div className="card p-5">
          <h3 className="mb-3 font-semibold text-slate-900">Kỹ năng được yêu cầu nhiều nhất</h3>
          <div className="flex flex-wrap gap-2">
            {topSkills.map((skill) => (
              <Badge key={skill} color="blue">{skill}</Badge>
            ))}
          </div>
        </div>
      )}
    </div>
  );
}
