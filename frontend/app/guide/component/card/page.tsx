import Card from "@/shared/components/Card/Card"
import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"

const basicCode = `<Card>기본 카드</Card>`

const linkCode = `<Card href="/guide">오버뷰로 이동</Card>`

const page = () => {
  return (
    <div className="content">
      <Title
        title="Card"
        desc="내용을 묶는 상자입니다. href를 넣으면 전체가 링크가 됩니다."
      />

      <GuideBox
        title="기본"
        code={basicCode}
        collapsible
      >
        <Card>기본 카드</Card>
      </GuideBox>

      <GuideBox
        title="링크 카드"
        code={linkCode}
        collapsible
      >
        <Card href="/guide">오버뷰로 이동</Card>
      </GuideBox>
    </div>
  )
}
export default page
