import CountCard from "@/shared/components/CountCard/CountCard";
import "./overview.css";
import Badge from "@/shared/components/Badge/Badge";
import FeatureCard from "@/shared/components/FeatureCard/FeatureCard";
import { menuList } from "@/app/guide/constants/navigation";

export default function Overview() {
  const countDatas = [
    { title: "공통 컴포넌트", count: 13, desc: "shared/components" },
    { title: "컬러 토큰", count: 37, desc: "variables.css · --color*" },
  ];

  const featureDatas = [
    {
      icon: "/icons/icon_overview1.png",
      title: "디자인 토큰",
      desc: "컬러, 타이포그래피, 스페이싱, 레디어스, 쉐도우",
      href: menuList.find((menu) => menu.section === "color")?.path,
    },
    {
      icon: "/icons/icon_overview2.png",
      title: "컴포넌트",
      desc: "버튼, 입력창, 체크박스, 라디오, 배지, 카드",
      href: menuList.find((menu) => menu.section === "component")?.path,
    },
    {
      icon: "/icons/icon_overview3.png",
      title: "만들 것",
      desc: "시안에 필요한 페이지와 컴포넌트 목록",
      href: menuList.find((menu) => menu.section === "plan")?.path,
    },
  ];

  return (
    <>
      <section>
        <div className="overviewBox">
          <Badge desc="v2.0" type="primary" />
          <h1 className="title">ITDO Design System</h1>
          <span className="desc">
            ITDO 웹사이트에서 쓰는 디자인 토큰과 공통 컴포넌트를 모아 둔 가이드입니다.
          </span>
        </div>
      </section>

      <section>
        <CountCard datas={countDatas} />
      </section>

      <section>
        <FeatureCard datas={featureDatas} />
      </section>
    </>
  )
}
