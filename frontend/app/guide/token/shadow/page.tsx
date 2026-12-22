import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"
import "./shadow.css"

type ShadowItem = {
  title: string;
  info: string;
  desc: string;
}

const shadowList: ShadowItem[] = [
  { title: "shadowFloat", info: "0 30px 60px rgba(0, 0, 0, 0.5)", desc: "히어로 플로팅 카드" },
  { title: "shadowFab", info: "0 10px 30px rgba(0, 0, 0, 0.5)", desc: "우하단 상담 버튼 · 토스트" },
  { title: "shadowNode", info: "0 0 0 6px var(--orangeA18)", desc: "활성 노드 링" },
]

const page = () => {
  return (
    <div className="content">
      <Title
        title="Shadow"
        desc="표면 구분은 border가 먼저이고, 그림자는 떠 있는 정도를 나타낼 때만 씁니다."
      />

      <GuideBox title="단계">
        {shadowList.map((shadow) => (
          <div className="shadowBox" style={{ boxShadow: `var(--${shadow.title})` }} key={shadow.title}>
            <div className="shadowInfo">
              <strong>{shadow.title}</strong>
              <span>{shadow.desc}</span>
              <span>{shadow.info}</span>
            </div>
          </div>
        ))}
      </GuideBox>
    </div>
  )
}

export default page
